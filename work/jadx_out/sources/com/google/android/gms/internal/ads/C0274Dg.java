package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.util.ArrayList;

/* renamed from: com.google.android.gms.internal.ads.Dg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0274Dg {

    /* renamed from: a, reason: collision with root package name */
    public final Iu f7771a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f7772b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public ByteBuffer[] f7773c = new ByteBuffer[0];

    /* renamed from: d, reason: collision with root package name */
    public boolean f7774d;

    public C0274Dg(Iu iu) {
        this.f7771a = iu;
        Ig ig = Ig.e;
        this.f7774d = false;
    }

    public final Ig a(Ig ig) {
        if (!ig.equals(Ig.e)) {
            int i6 = 0;
            while (true) {
                Iu iu = this.f7771a;
                if (i6 < iu.f8797n) {
                    InterfaceC0609eh interfaceC0609eh = (InterfaceC0609eh) iu.get(i6);
                    Ig a6 = interfaceC0609eh.a(ig);
                    if (interfaceC0609eh.h()) {
                        K.W(!a6.equals(Ig.e));
                        ig = a6;
                    }
                    i6++;
                } else {
                    return ig;
                }
            }
        } else {
            throw new Vg(ig);
        }
    }

    public final void b() {
        ArrayList arrayList = this.f7772b;
        arrayList.clear();
        this.f7774d = false;
        int i6 = 0;
        while (true) {
            Iu iu = this.f7771a;
            if (i6 >= iu.f8797n) {
                break;
            }
            InterfaceC0609eh interfaceC0609eh = (InterfaceC0609eh) iu.get(i6);
            interfaceC0609eh.f();
            if (interfaceC0609eh.h()) {
                arrayList.add(interfaceC0609eh);
            }
            i6++;
        }
        this.f7773c = new ByteBuffer[arrayList.size()];
        for (int i7 = 0; i7 <= e(); i7++) {
            this.f7773c[i7] = ((InterfaceC0609eh) arrayList.get(i7)).e();
        }
    }

    public final boolean c() {
        if (this.f7774d && ((InterfaceC0609eh) this.f7772b.get(e())).g() && !this.f7773c[e()].hasRemaining()) {
            return true;
        }
        return false;
    }

    public final boolean d() {
        if (!this.f7772b.isEmpty()) {
            return true;
        }
        return false;
    }

    public final int e() {
        return this.f7773c.length - 1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C0274Dg) {
                C0274Dg c0274Dg = (C0274Dg) obj;
                Iu iu = this.f7771a;
                if (iu.f8797n == c0274Dg.f7771a.f8797n) {
                    for (int i6 = 0; i6 < iu.f8797n; i6++) {
                        if (iu.get(i6) == c0274Dg.f7771a.get(i6)) {
                        }
                    }
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public final void f(ByteBuffer byteBuffer) {
        boolean z5;
        ByteBuffer byteBuffer2;
        do {
            z5 = false;
            for (int i6 = 0; i6 <= e(); i6++) {
                if (!this.f7773c[i6].hasRemaining()) {
                    ArrayList arrayList = this.f7772b;
                    InterfaceC0609eh interfaceC0609eh = (InterfaceC0609eh) arrayList.get(i6);
                    if (interfaceC0609eh.g()) {
                        if (!this.f7773c[i6].hasRemaining() && i6 < e()) {
                            ((InterfaceC0609eh) arrayList.get(i6 + 1)).j();
                        }
                    } else {
                        if (i6 > 0) {
                            byteBuffer2 = this.f7773c[i6 - 1];
                        } else if (byteBuffer.hasRemaining()) {
                            byteBuffer2 = byteBuffer;
                        } else {
                            byteBuffer2 = InterfaceC0609eh.f12033a;
                        }
                        long remaining = byteBuffer2.remaining();
                        interfaceC0609eh.b(byteBuffer2);
                        this.f7773c[i6] = interfaceC0609eh.e();
                        boolean z6 = true;
                        if (remaining - byteBuffer2.remaining() <= 0 && !this.f7773c[i6].hasRemaining()) {
                            z6 = false;
                        }
                        z5 |= z6;
                    }
                }
            }
        } while (z5);
    }

    public final int hashCode() {
        return this.f7771a.hashCode();
    }
}
