package b1;

import java.util.ArrayDeque;
import s1.m;

/* renamed from: b1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0216c {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayDeque f6676a;

    public C0216c(int i6) {
        switch (i6) {
            case 1:
                char[] cArr = m.f23994a;
                this.f6676a = new ArrayDeque(0);
                return;
            default:
                this.f6676a = new ArrayDeque();
                return;
        }
    }

    public C0215b a() {
        C0215b c0215b;
        synchronized (this.f6676a) {
            c0215b = (C0215b) this.f6676a.poll();
        }
        if (c0215b == null) {
            return new C0215b();
        }
        return c0215b;
    }

    public void b(C0215b c0215b) {
        synchronized (this.f6676a) {
            try {
                if (this.f6676a.size() < 10) {
                    this.f6676a.offer(c0215b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void c(W0.c cVar) {
        cVar.f3794b = null;
        cVar.f3795c = null;
        this.f6676a.offer(cVar);
    }
}
