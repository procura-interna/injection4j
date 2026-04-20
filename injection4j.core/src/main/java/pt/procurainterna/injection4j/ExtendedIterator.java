package pt.procurainterna.injection4j;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class ExtendedIterator<T> implements Iterator<T> {

    private final Iterator<T> iterator;
    private final Iterator<T> extension;

    public ExtendedIterator(final Iterator<T> iterator, final Iterator<T> extension) {
        this.iterator = iterator;
        this.extension = extension;
    }

    @Override
    public boolean hasNext() {
        return iterator.hasNext() || extension.hasNext();
    }

    @Override
    public T next() {
        if (iterator.hasNext()) {
            return iterator.next();
        }

        if (!extension.hasNext()) {
            throw new NoSuchElementException();
        }

        return extension.next();
    }

}
