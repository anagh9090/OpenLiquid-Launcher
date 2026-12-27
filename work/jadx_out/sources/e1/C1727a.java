package e1;

import X0.h;
import X0.i;
import com.bumptech.glide.load.data.l;
import d1.C1708b;
import d1.C1715i;
import d1.p;
import d1.q;
import d1.r;
import d1.s;
import java.util.ArrayDeque;

/* renamed from: e1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1727a implements s {

    /* renamed from: b, reason: collision with root package name */
    public static final h f21262b = h.a(2500, "com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout");

    /* renamed from: a, reason: collision with root package name */
    public final C1708b f21263a;

    public C1727a(C1708b c1708b) {
        this.f21263a = c1708b;
    }

    @Override // d1.s
    public final r a(Object obj, int i6, int i7, i iVar) {
        C1715i c1715i = (C1715i) obj;
        C1708b c1708b = this.f21263a;
        if (c1708b != null) {
            q a6 = q.a(c1715i);
            p pVar = (p) c1708b.f21053l;
            Object c6 = pVar.c(a6);
            ArrayDeque arrayDeque = q.f21082b;
            synchronized (arrayDeque) {
                arrayDeque.offer(a6);
            }
            C1715i c1715i2 = (C1715i) c6;
            if (c1715i2 == null) {
                pVar.f(q.a(c1715i), c1715i);
            } else {
                c1715i = c1715i2;
            }
        }
        return new r(c1715i, new l(c1715i, ((Integer) iVar.c(f21262b)).intValue()));
    }

    @Override // d1.s
    public final /* bridge */ /* synthetic */ boolean b(Object obj) {
        return true;
    }
}
