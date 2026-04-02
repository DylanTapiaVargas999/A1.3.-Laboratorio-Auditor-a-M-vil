package com.sonyericsson.music.artdecoder;

import java.util.concurrent.LinkedBlockingDeque;
/* loaded from: classes.dex */
public class BlockingStack<T> extends LinkedBlockingDeque<T> {
    private static final long serialVersionUID = 1;

    @Override // java.util.concurrent.LinkedBlockingDeque, java.util.Queue, java.util.concurrent.BlockingDeque, java.util.concurrent.BlockingQueue, java.util.Deque
    public boolean offer(T t) {
        return super.offerFirst(t);
    }

    @Override // java.util.concurrent.LinkedBlockingDeque, java.util.AbstractQueue, java.util.Queue, java.util.concurrent.BlockingDeque, java.util.Deque
    public T remove() {
        return (T) super.removeFirst();
    }
}
