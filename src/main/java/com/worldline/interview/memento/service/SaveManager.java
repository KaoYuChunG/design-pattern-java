package com.worldline.interview.memento.service;

import com.worldline.interview.memento.model.CharacterMemento;

import java.util.HashMap;
import java.util.Stack;

public class SaveManager {
    private final HashMap<String, Stack<CharacterMemento>> characterSaves = new HashMap<>();

    public void save(String characterName, CharacterMemento memento) {
        characterSaves.computeIfAbsent(characterName, k -> new Stack<>()).push(memento);
    }

    public CharacterMemento load(String characterName) {
        Stack<CharacterMemento> stack = characterSaves.get(characterName);
        if (stack != null && !stack.isEmpty()) {
            return stack.pop();
        }
        return null;
    }
}
