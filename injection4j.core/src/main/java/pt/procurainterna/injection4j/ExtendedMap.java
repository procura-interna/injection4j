package pt.procurainterna.injection4j;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

public class ExtendedMap<K, V> implements Map<K, V> {

    private final Map<K, V> map;
    private final Map<K, V> extension;

    public ExtendedMap(final Map<K, V> map, final Map<K, V> extension) {
        this.map = map;
        this.extension = extension;
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("Unsupported");
    }

    @Override
    public boolean isEmpty() {
        return map.isEmpty() && extension.isEmpty();
    }

    @Override
    public boolean containsKey(Object key) {
        return map.containsKey(key) || extension.containsKey(key);
    }

    @Override
    public boolean containsValue(Object value) {
        return map.containsValue(value) || extension.containsValue(value);
    }

    @Override
    public V get(Object key) {
        final V value = map.get(key);
        if (value != null) {
            return value;
        }

        return extension.get(key);
    }

    @Override
    public V put(K key, V value) {
        throw new UnsupportedOperationException("Unmodifiable");
    }

    @Override
    public V remove(Object key) {
        throw new UnsupportedOperationException("Unmodifiable");
    }

    @Override
    public void putAll(Map<? extends K, ? extends V> m) {
        throw new UnsupportedOperationException("Unmodifiable");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("Unmodifiable");
    }

    @Override
    public Set<K> keySet() {
        return new ExtendedSet<>(map.keySet(), extension.keySet());
    }

    @Override
    public Collection<V> values() {
        return new ExtendedCollection<>(map.values(), extension.values());
    }

    @Override
    public Set<Entry<K, V>> entrySet() {
        return new ExtendedSet<>(map.entrySet(), extension.entrySet());
    }

}
