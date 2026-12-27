package j3;

import com.luutinhit.launcher6.C1558c;

/* renamed from: j3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1842a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21890a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f21891b;

    public /* synthetic */ C1842a(int i6, Object obj) {
        this.f21890a = i6;
        this.f21891b = obj;
    }

    public final String a() {
        switch (this.f21890a) {
            case 0:
                C1558c c1558c = (C1558c) this.f21891b;
                if (c1558c != null) {
                    return String.valueOf(c1558c.f18371y);
                }
                return null;
            default:
                return (String) this.f21891b;
        }
    }

    public final int b() {
        switch (this.f21890a) {
            case 0:
                return 1;
            default:
                return 0;
        }
    }
}
