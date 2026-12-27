package com.google.android.gms.internal.ads;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.google.android.gms.internal.ads.rC, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1166rC implements Iterator, Closeable, AutoCloseable {

    /* renamed from: q, reason: collision with root package name */
    public static final Z3 f13938q = new Z3("eof ", 1);

    /* renamed from: k, reason: collision with root package name */
    public U3 f13939k;

    /* renamed from: l, reason: collision with root package name */
    public C0650fe f13940l;

    /* renamed from: m, reason: collision with root package name */
    public W3 f13941m = null;

    /* renamed from: n, reason: collision with root package name */
    public long f13942n = 0;

    /* renamed from: o, reason: collision with root package name */
    public long f13943o = 0;

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f13944p = new ArrayList();

    static {
        Ct.w(AbstractC1166rC.class);
    }

    @Override // java.util.Iterator
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final W3 next() {
        W3 a6;
        W3 w32 = this.f13941m;
        if (w32 != null && w32 != f13938q) {
            this.f13941m = null;
            return w32;
        }
        C0650fe c0650fe = this.f13940l;
        if (c0650fe != null && this.f13942n < this.f13943o) {
            try {
                synchronized (c0650fe) {
                    this.f13940l.f12124k.position((int) this.f13942n);
                    a6 = this.f13939k.a(this.f13940l, this);
                    this.f13942n = this.f13940l.c();
                }
                return a6;
            } catch (EOFException unused) {
                throw new NoSuchElementException();
            } catch (IOException unused2) {
                throw new NoSuchElementException();
            }
        }
        this.f13941m = f13938q;
        throw new NoSuchElementException();
    }

    public void close() {
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        W3 w32 = this.f13941m;
        Z3 z32 = f13938q;
        if (w32 == z32) {
            return false;
        }
        if (w32 != null) {
            return true;
        }
        try {
            this.f13941m = next();
            return true;
        } catch (NoSuchElementException unused) {
            this.f13941m = z32;
            return false;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("[");
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f13944p;
            if (i6 < arrayList.size()) {
                if (i6 > 0) {
                    sb.append(";");
                }
                sb.append(((W3) arrayList.get(i6)).toString());
                i6++;
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
