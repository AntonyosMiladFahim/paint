package com.example.paint;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.multipart.MultipartFile;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import java.util.UUID;

class Action {
    enum ActionType { CREATE, DELETE, EDIT, COPY }

    public String shapeId;
    public ActionType type;
    public Shape previousState; // For EDIT or DELETE
    public Shape newState;      // For CREATE, EDIT, COPY

    public Action(String shapeId, ActionType type, Shape previousState, Shape newState) {
        this.shapeId = shapeId;
        this.type = type;
        this.previousState = previousState;
        this.newState = newState;
    }
}

@RestController
@RequestMapping("/api/shapes")
public class ShapeController {
    private final ShapeFactory shapeFactory = new ShapeFactory();
    private final Map<String, Shape> shapeMap = new HashMap<>();
    private final Stack<Action> undoStack = new Stack<>();
    private final Stack<Action> redoStack = new Stack<>();

    @PostMapping("/create/{type}")
    public ResponseEntity<String> createShape(@PathVariable String type, @RequestBody ShapeParams params) {
        String id = UUID.randomUUID().toString();
        Shape shape = shapeFactory.getShape(type, params);
        if (shape == null) {
            return ResponseEntity.badRequest().body("Invalid shape type or parameters.");
        }
        shapeMap.put(id, shape);
        undoStack.push(new Action(id, Action.ActionType.CREATE, null, shape.clone()));
        redoStack.clear();
        shape.draw();
        String responseBody = String.format(
                "{\"message\": \"Shape created successfully.\", \"id\": \"%s\"}",
                id
        );
        return ResponseEntity.ok(responseBody);
    }

    @PostMapping("/delete/{id}")
    public ResponseEntity<String> deleteShape(@PathVariable String id) {
        Shape removed = shapeMap.remove(id);
        if (removed == null) {
            return ResponseEntity.badRequest().body("Shape not found.");
        }
        undoStack.push(new Action(id, Action.ActionType.DELETE, removed.clone(), null));
        redoStack.clear();
        return ResponseEntity.ok("Shape deleted" + id);
    }

    @PostMapping("/edit/{id}")
    public ResponseEntity<String> editShape(@PathVariable String id, @RequestBody ShapeParams params) {
        Shape existing = shapeMap.get(id);
        if (existing == null) {
            return ResponseEntity.badRequest().body("Shape not found.");
        }
        Shape newShape = shapeFactory.getShape(existing.getClass().getSimpleName(), params);
        shapeMap.put(id, newShape);
        newShape.draw();
        undoStack.push(new Action(id, Action.ActionType.EDIT, existing.clone(), newShape.clone()));
        redoStack.clear();
        return ResponseEntity.ok("Shape edited" + id);
    }

    @PostMapping("/copy/{id}")public ResponseEntity<String> copyShape(@PathVariable String id){
        Shape existing = shapeMap.get(id);
        if (existing == null) {
            return ResponseEntity.badRequest().body("Shape not found for ID: " + id);
        }
        String newId = UUID.randomUUID().toString();
        Shape newShape = existing.clone();
        shapeMap.put(newId, newShape);
        // newShape.clone() is used to ensure the object saved to the stack is immutable (deep copy)
        undoStack.push(new Action(newId, Action.ActionType.COPY, null, newShape.clone()));
        redoStack.clear();
        newShape.draw();
        String responseBody = String.format(
                "{\"message\": \"Shape copied successfully.\", \"id\": \"%s\"}",
                newId
        );
        return ResponseEntity.ok(responseBody);
    }

    @PostMapping("/undo")
    public ResponseEntity<String> undo() {
        if (undoStack.isEmpty()) return ResponseEntity.badRequest().body("Can't undo");
        Action action = undoStack.pop();
        switch (action.type) {
            case CREATE -> shapeMap.remove(action.shapeId);
            case DELETE -> shapeMap.put(action.shapeId, action.previousState);
            case EDIT -> shapeMap.put(action.shapeId, action.previousState);
            case COPY -> shapeMap.remove(action.shapeId);
        }
        redoStack.push(action);
        return ResponseEntity.ok("Undo Successful");
    }

    @PostMapping("/redo")
    public ResponseEntity<String> redo() {
        if (redoStack.isEmpty()) return ResponseEntity.badRequest().body("Can't redo");
        Action action = redoStack.pop();
        switch (action.type) {
            case CREATE -> shapeMap.put(action.shapeId, action.newState);
            case DELETE -> shapeMap.remove(action.shapeId);
            case EDIT -> shapeMap.put(action.shapeId, action.newState);
            case COPY -> shapeMap.put(action.shapeId, action.newState);
        }
        undoStack.push(action);
        return ResponseEntity.ok("Redo Successful");
    }

    @PostMapping("/save/json")
    public ResponseEntity<byte[]> saveJson() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            byte[] jsonBytes = mapper.writerWithDefaultPrettyPrinter()
                    .writeValueAsBytes(shapeMap);

            shapeFactory.ShapeArray.clear();
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setContentDispositionFormData("attachment", "shapes.json");
            return new ResponseEntity<>(jsonBytes, headers, HttpStatus.OK);
        }
        catch (Exception e) {
            return ResponseEntity.badRequest().body(null);
        }
    }
    @PostMapping("/save/xml")
    public ResponseEntity<byte[]> saveXml() {
        try {
            XmlMapper xmlMapper = new XmlMapper();
            String xmlString = xmlMapper.writerWithDefaultPrettyPrinter()
                    .writeValueAsString(shapeMap);

            String xmlWithDeclaration = "<?xml version=\"1.0\" encoding=\"ISO-8859-1\"?>\n" + xmlString;
            byte[] xmlBytes = xmlWithDeclaration.getBytes("ISO-8859-1");

            shapeFactory.ShapeArray.clear();

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(new MediaType("application", "xml", java.nio.charset.Charset.forName("ISO-8859-1")));
            headers.setContentDispositionFormData("attachment", "shapes.xml");

            return new ResponseEntity<>(xmlBytes, headers, HttpStatus.OK);
        }
        catch (Exception e) {
            return ResponseEntity.badRequest().body(null);
        }
    }
    @PostMapping("/load/json")
    public ResponseEntity<String> loadJSON(@RequestParam("file") MultipartFile file) {
        try {
            ObjectMapper mapper = new ObjectMapper();

            Map<String, Shape> loaded = mapper.readValue(
                    file.getInputStream(),
                    new TypeReference<Map<String, Shape>>() {}
            );

            shapeMap.clear();
            undoStack.clear();
            redoStack.clear();
            shapeMap.putAll(loaded);

            return ResponseEntity.ok("JSON loaded successfully.");
        }
        catch (Exception e) {
            return ResponseEntity.badRequest().body("Error loading JSON: " + e.getMessage());
        }
    }
    @PostMapping("/load/xml")
    public ResponseEntity<String> loadXML(@RequestParam("file") MultipartFile file) {
        try {
            XmlMapper xmlMapper = new XmlMapper();

            String xmlContent = new String(file.getBytes(), "ISO-8859-1");

            Map<String, Shape> loaded = xmlMapper.readValue(
                    xmlContent,
                    new TypeReference<Map<String, Shape>>() {}
            );

            shapeMap.clear();
            undoStack.clear();
            redoStack.clear();
            shapeMap.putAll(loaded);

            return ResponseEntity.ok("XML loaded successfully.");
        }
        catch (Exception e) {
            return ResponseEntity.badRequest().body("Error loading XML: " + e.getMessage());
        }
    }

    @PostMapping("/clear")
    public ResponseEntity<String> clearAll() {
        shapeMap.clear();
        undoStack.clear();
        redoStack.clear();
        shapeFactory.ShapeArray.clear();
        return ResponseEntity.ok("All shapes cleared successfully.");
    }
}
