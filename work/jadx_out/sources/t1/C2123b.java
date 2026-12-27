package t1;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import w.f;
import x.C2216b;

/* renamed from: t1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2123b {

    /* renamed from: a, reason: collision with root package name */
    public Object f24102a;

    /* renamed from: b, reason: collision with root package name */
    public Object f24103b;

    /* renamed from: c, reason: collision with root package name */
    public Object f24104c;

    public C2123b(N.c cVar, InterfaceC2122a interfaceC2122a, com.bumptech.glide.manager.e eVar) {
        this.f24104c = cVar;
        this.f24102a = interfaceC2122a;
        this.f24103b = eVar;
    }

    public Object a() {
        Object a6 = ((N.c) this.f24104c).a();
        if (a6 == null) {
            a6 = ((InterfaceC2122a) this.f24102a).p();
            if (Log.isLoggable("FactoryPools", 2)) {
                a6.getClass().toString();
            }
        }
        if (a6 instanceof InterfaceC2124c) {
            ((InterfaceC2124c) a6).b().f24106a = false;
        }
        return a6;
    }

    public boolean b(int i6, androidx.constraintlayout.widget.e eVar, w.e eVar2) {
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        w.d[] dVarArr = eVar2.f24451T;
        w.d dVar = dVarArr[0];
        C2216b c2216b = (C2216b) this.f24103b;
        c2216b.f24948a = dVar;
        boolean z9 = true;
        c2216b.f24949b = dVarArr[1];
        c2216b.f24950c = eVar2.q();
        c2216b.f24951d = eVar2.k();
        c2216b.f24954i = false;
        c2216b.f24955j = i6;
        w.d dVar2 = c2216b.f24948a;
        w.d dVar3 = w.d.f24429m;
        if (dVar2 == dVar3) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (c2216b.f24949b == dVar3) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z5 && eVar2.f24455X > 0.0f) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (z6 && eVar2.f24455X > 0.0f) {
            z8 = true;
        } else {
            z8 = false;
        }
        w.d dVar4 = w.d.f24427k;
        int[] iArr = eVar2.f24493t;
        if (z7 && iArr[0] == 4) {
            c2216b.f24948a = dVar4;
        }
        if (z8 && iArr[1] == 4) {
            c2216b.f24949b = dVar4;
        }
        eVar.b(eVar2, c2216b);
        eVar2.M(c2216b.e);
        eVar2.J(c2216b.f24952f);
        eVar2.f24436E = c2216b.f24953h;
        int i7 = c2216b.g;
        eVar2.f24461b0 = i7;
        if (i7 <= 0) {
            z9 = false;
        }
        eVar2.f24436E = z9;
        c2216b.f24955j = 0;
        return c2216b.f24954i;
    }

    public boolean c(Object obj) {
        if (obj instanceof InterfaceC2124c) {
            ((InterfaceC2124c) obj).b().f24106a = true;
        }
        switch (((com.bumptech.glide.manager.e) this.f24103b).f6855k) {
            case 20:
                break;
            default:
                ((List) obj).clear();
                break;
        }
        return ((N.c) this.f24104c).c(obj);
    }

    public void d(f fVar, int i6, int i7, int i8) {
        int i9 = fVar.f24463c0;
        int i10 = fVar.f24465d0;
        fVar.f24463c0 = 0;
        fVar.f24465d0 = 0;
        fVar.M(i7);
        fVar.J(i8);
        if (i9 < 0) {
            fVar.f24463c0 = 0;
        } else {
            fVar.f24463c0 = i9;
        }
        if (i10 < 0) {
            fVar.f24465d0 = 0;
        } else {
            fVar.f24465d0 = i10;
        }
        f fVar2 = (f) this.f24104c;
        fVar2.f24518w0 = i6;
        fVar2.S();
    }

    public void e(f fVar) {
        ArrayList arrayList = (ArrayList) this.f24102a;
        arrayList.clear();
        int size = fVar.f24515t0.size();
        for (int i6 = 0; i6 < size; i6++) {
            w.e eVar = (w.e) fVar.f24515t0.get(i6);
            w.d[] dVarArr = eVar.f24451T;
            w.d dVar = dVarArr[0];
            w.d dVar2 = w.d.f24429m;
            if (dVar == dVar2 || dVarArr[1] == dVar2) {
                arrayList.add(eVar);
            }
        }
        fVar.f24517v0.f24959b = true;
    }
}
