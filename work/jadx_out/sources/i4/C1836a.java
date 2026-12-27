package i4;

import java.io.PrintStream;
import java.io.PrintWriter;

/* renamed from: i4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1836a extends c2.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f21859o;

    /* renamed from: p, reason: collision with root package name */
    public final Object f21860p;

    public /* synthetic */ C1836a(int i6, Object obj) {
        this.f21859o = i6;
        this.f21860p = obj;
    }

    @Override // c2.a
    public final void V(String str) {
        switch (this.f21859o) {
            case 0:
                ((PrintStream) this.f21860p).println((Object) str);
                return;
            default:
                ((PrintWriter) this.f21860p).println((Object) str);
                return;
        }
    }
}
