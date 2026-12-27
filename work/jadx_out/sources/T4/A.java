package T4;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import q3.C2030b;

/* loaded from: classes.dex */
public final class A implements Cloneable {

    /* renamed from: k, reason: collision with root package name */
    public final x f3312k;

    /* renamed from: l, reason: collision with root package name */
    public W4.k f3313l;

    /* renamed from: m, reason: collision with root package name */
    public final B f3314m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f3315n;

    public A(x xVar, B b2) {
        this.f3312k = xVar;
        this.f3314m = b2;
    }

    public final void a(m2.h hVar) {
        synchronized (this) {
            if (!this.f3315n) {
                this.f3315n = true;
            } else {
                throw new IllegalStateException("Already Executed");
            }
        }
        W4.k kVar = this.f3313l;
        kVar.getClass();
        kVar.f3992f = a5.j.f4708a.k();
        kVar.f3991d.getClass();
        this.f3312k.f3505k.a(new z(this, hVar));
    }

    public final G b() {
        synchronized (this) {
            if (!this.f3315n) {
                this.f3315n = true;
            } else {
                throw new IllegalStateException("Already Executed");
            }
        }
        this.f3313l.e.i();
        W4.k kVar = this.f3313l;
        kVar.getClass();
        kVar.f3992f = a5.j.f4708a.k();
        kVar.f3991d.getClass();
        try {
            this.f3312k.f3505k.b(this);
            return d();
        } finally {
            C2030b c2030b = this.f3312k.f3505k;
            c2030b.h((ArrayDeque) c2030b.f23490n, this);
        }
    }

    public final Object clone() {
        B b2 = this.f3314m;
        x xVar = this.f3312k;
        A a6 = new A(xVar, b2);
        a6.f3313l = new W4.k(xVar, a6);
        return a6;
    }

    public final G d() {
        ArrayList arrayList = new ArrayList();
        x xVar = this.f3312k;
        arrayList.addAll(xVar.f3508n);
        arrayList.add(new X4.a(1, xVar));
        arrayList.add(new X4.a(0, xVar.f3512r));
        arrayList.add(new V4.a(0));
        arrayList.add(new V4.a(1));
        arrayList.addAll(xVar.f3509o);
        arrayList.add(new V4.a(2));
        W4.k kVar = this.f3313l;
        B b2 = this.f3314m;
        X4.e eVar = new X4.e(arrayList, kVar, null, 0, b2, this, xVar.f3502F, xVar.f3503G, xVar.f3504H);
        boolean z5 = false;
        try {
            try {
                G a6 = eVar.a(b2);
                if (!this.f3313l.d()) {
                    this.f3313l.f(null);
                    return a6;
                }
                U4.b.c(a6);
                throw new IOException("Canceled");
            } catch (IOException e) {
                z5 = true;
                throw this.f3313l.f(e);
            }
        } catch (Throwable th) {
            if (!z5) {
                this.f3313l.f(null);
            }
            throw th;
        }
    }

    public final String e() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.f3313l.d()) {
            str = "canceled ";
        } else {
            str = "";
        }
        sb.append(str);
        sb.append("call");
        sb.append(" to ");
        sb.append(this.f3314m.f3316a.k());
        return sb.toString();
    }
}
