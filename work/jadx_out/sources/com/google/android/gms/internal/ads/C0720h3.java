package com.google.android.gms.internal.ads;

import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.h3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0720h3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12331a;

    /* renamed from: b, reason: collision with root package name */
    public final List f12332b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC0455b0[] f12333c;

    public C0720h3(int i6, List list) {
        this.f12331a = i6;
        switch (i6) {
            case 1:
                this.f12332b = list;
                this.f12333c = new InterfaceC0455b0[list.size()];
                return;
            default:
                this.f12332b = list;
                this.f12333c = new InterfaceC0455b0[list.size()];
                return;
        }
    }

    public void a(long j6, C0660fo c0660fo) {
        if (c0660fo.n() >= 9) {
            int p5 = c0660fo.p();
            int p6 = c0660fo.p();
            int u4 = c0660fo.u();
            if (p5 == 434 && p6 == 1195456820 && u4 == 3) {
                AbstractC0821jb.j(j6, c0660fo, this.f12333c);
            }
        }
    }

    public final void b(H h6, C0850k3 c0850k3) {
        switch (this.f12331a) {
            case 0:
                int i6 = 0;
                while (true) {
                    InterfaceC0455b0[] interfaceC0455b0Arr = this.f12333c;
                    if (i6 < interfaceC0455b0Arr.length) {
                        c0850k3.b();
                        c0850k3.c();
                        InterfaceC0455b0 r5 = h6.r(c0850k3.f12752c, 3);
                        A0 a02 = (A0) this.f12332b.get(i6);
                        String str = a02.f7130m;
                        boolean z5 = true;
                        if (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) {
                            z5 = false;
                        }
                        K.S("Invalid closed caption MIME type provided: ".concat(String.valueOf(str)), z5);
                        String str2 = a02.f7120a;
                        if (str2 == null) {
                            c0850k3.c();
                            str2 = (String) c0850k3.e;
                        }
                        S s4 = new S();
                        s4.f10043a = str2;
                        s4.b(str);
                        s4.e = a02.e;
                        s4.f10046d = a02.f7123d;
                        s4.f10040D = a02.f7116E;
                        s4.f10054n = a02.f7132o;
                        r5.c(new A0(s4));
                        interfaceC0455b0Arr[i6] = r5;
                        i6++;
                    } else {
                        return;
                    }
                }
                break;
            default:
                int i7 = 0;
                while (true) {
                    InterfaceC0455b0[] interfaceC0455b0Arr2 = this.f12333c;
                    if (i7 < interfaceC0455b0Arr2.length) {
                        c0850k3.b();
                        c0850k3.c();
                        InterfaceC0455b0 r6 = h6.r(c0850k3.f12752c, 3);
                        A0 a03 = (A0) this.f12332b.get(i7);
                        String str3 = a03.f7130m;
                        boolean z6 = true;
                        if (!"application/cea-608".equals(str3) && !"application/cea-708".equals(str3)) {
                            z6 = false;
                        }
                        K.S("Invalid closed caption MIME type provided: ".concat(String.valueOf(str3)), z6);
                        S s5 = new S();
                        c0850k3.c();
                        s5.f10043a = (String) c0850k3.e;
                        s5.b(str3);
                        s5.e = a03.e;
                        s5.f10046d = a03.f7123d;
                        s5.f10040D = a03.f7116E;
                        s5.f10054n = a03.f7132o;
                        r6.c(new A0(s5));
                        interfaceC0455b0Arr2[i7] = r6;
                        i7++;
                    } else {
                        return;
                    }
                }
                break;
        }
    }
}
