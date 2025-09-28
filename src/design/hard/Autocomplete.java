package design.hard;
import java.util.*;

public class Autocomplete {
}



class AutocompleteSystem {
    class TrieNode {
        Map<Character, TrieNode> children = new HashMap<>();
        boolean isWord = false;
    }

    private TrieNode root = new TrieNode();

    public void insert(String word) {
        TrieNode node = root;
        for (char c : word.toCharArray()) {
            node = node.children.computeIfAbsent(c, k -> new TrieNode());
        }
        node.isWord = true;
    }

    public List<String> getSuggestions(String prefix) {
        TrieNode node = root;
        for (char c : prefix.toCharArray()) {
            if (!node.children.containsKey(c)) return new ArrayList<>();
            node = node.children.get(c);
        }
        List<String> results = new ArrayList<>();
        dfs(node, prefix, results);
        return results;
    }

    private void dfs(TrieNode node, String word, List<String> res) {
        if (node.isWord) res.add(word);
        for (char c : node.children.keySet()) {
            dfs(node.children.get(c), word + c, res);
        }
    }
}

// ✅ Main for AutocompleteSystem
 class AutocompleteDemo {
    public static void main(String[] args) {
        AutocompleteSystem ac = new AutocompleteSystem();
        ac.insert("apple");
        ac.insert("app");
        ac.insert("apricot");
        ac.insert("banana");

        System.out.println("Suggestions for 'ap': " + ac.getSuggestions("ap"));
        // [apple, app, apricot]
        System.out.println("Suggestions for 'ba': " + ac.getSuggestions("ba"));
        // [banana]
    }
}
