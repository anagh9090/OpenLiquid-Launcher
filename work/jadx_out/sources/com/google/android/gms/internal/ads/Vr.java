package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Date;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class Vr implements Yr {
    public static final Vr e = new Vr(new Object());

    /* renamed from: a, reason: collision with root package name */
    public boolean f10738a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f10739b;

    /* renamed from: c, reason: collision with root package name */
    public Object f10740c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f10741d;

    public Vr(Zr zr) {
        this.f10741d = zr;
    }

    public synchronized C0755hv a(C0574dq c0574dq) {
        InterfaceC0489br interfaceC0489br;
        InterfaceC0489br interfaceC0489br2;
        if (!this.f10739b && !this.f10738a && (interfaceC0489br = ((C0574dq) this.f10740c).g) != null && (interfaceC0489br2 = c0574dq.g) != null && interfaceC0489br.equals(interfaceC0489br2)) {
            this.f10738a = true;
            return (C0755hv) this.f10741d;
        }
        return null;
    }

    public synchronized void b(C1049oj c1049oj) {
        C1500yv Z5 = At.Z((C0755hv) this.f10741d, new C0373Tf(21), ((C0574dq) this.f10740c).e);
        Z5.a(new Rv(0, Z5, c1049oj), ((C0574dq) this.f10740c).e);
    }

    @Override // com.google.android.gms.internal.ads.Yr
    public void d(boolean z5) {
        Date date;
        if (!this.f10739b && z5) {
            Date date2 = new Date();
            Date date3 = (Date) this.f10740c;
            if (date3 == null || date2.after(date3)) {
                this.f10740c = date2;
                if (this.f10738a) {
                    Iterator it = Collections.unmodifiableCollection(Xr.f10972c.f10974b).iterator();
                    while (it.hasNext()) {
                        AbstractC0664fs abstractC0664fs = ((Pr) it.next()).f9789d;
                        Date date4 = (Date) this.f10740c;
                        if (date4 != null) {
                            date = (Date) date4.clone();
                        } else {
                            date = null;
                        }
                        abstractC0664fs.c(date);
                    }
                }
            }
        }
        this.f10739b = z5;
    }

    public Vr(Qq qq, Yi yi, C0574dq c0574dq) {
        this.f10738a = false;
        this.f10739b = false;
        this.f10740c = c0574dq;
        W2.a p5 = ((Cl) yi.f11062l).p(c0574dq.f11904b, c0574dq.f11903a, null);
        A1.c cVar = new A1.c(this, yi, qq, c0574dq, 6);
        Wv wv = c0574dq.e;
        this.f10741d = At.L(At.Z(p5, cVar, wv), Exception.class, new D9(this, yi), wv);
    }
}
