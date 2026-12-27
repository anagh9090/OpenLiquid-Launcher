package com.google.android.gms.internal.ads;

import B1.C0031n;
import android.net.Uri;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class Bt {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7413a;

    /* renamed from: b, reason: collision with root package name */
    public Object f7414b;

    /* renamed from: c, reason: collision with root package name */
    public Object f7415c;

    /* renamed from: d, reason: collision with root package name */
    public Object f7416d;

    public /* synthetic */ Bt() {
        this.f7413a = 7;
        this.f7414b = null;
        this.f7415c = null;
        this.f7416d = Gw.f8482E;
    }

    public static final Bt c(AbstractC1193rw abstractC1193rw) {
        int i6;
        Integer num;
        int i7;
        com.bumptech.glide.manager.w wVar = new com.bumptech.glide.manager.w(7);
        C1018nw c1018nw = new C1018nw(abstractC1193rw);
        C1110q c1110q = C1110q.f13734u;
        c1018nw.f13315c = c1110q;
        char c6 = 1;
        c1018nw.f13313a = true;
        ArrayList arrayList = (ArrayList) wVar.f6888n;
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            ((C1018nw) obj).f13313a = false;
        }
        arrayList.add(c1018nw);
        if (!wVar.f6887m) {
            wVar.f6887m = true;
            Ez z5 = Hz.z();
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int i9 = 0;
            while (i9 < arrayList.size() - 1) {
                int i10 = i9 + 1;
                if (((C1018nw) arrayList.get(i9)).f13315c == c1110q && ((C1018nw) arrayList.get(i10)).f13315c != c1110q) {
                    throw new GeneralSecurityException("Entries with 'withRandomId()' may only be followed by other entries with 'withRandomId()'.");
                }
                i9 = i10;
            }
            HashSet hashSet = new HashSet();
            int size2 = arrayList.size();
            Integer num2 = null;
            int i11 = 0;
            while (i11 < size2) {
                Object obj2 = arrayList.get(i11);
                i11++;
                C1018nw c1018nw2 = (C1018nw) obj2;
                c1018nw2.getClass();
                C1110q c1110q2 = c1018nw2.f13315c;
                if (c1110q2 != null) {
                    int i12 = 4;
                    if (c1110q2 == c1110q) {
                        i6 = 0;
                        while (true) {
                            if (i6 != 0 && !hashSet.contains(Integer.valueOf(i6))) {
                                break;
                            }
                            SecureRandom secureRandom = new SecureRandom();
                            byte[] bArr = new byte[i12];
                            int i13 = 0;
                            while (i13 == 0) {
                                secureRandom.nextBytes(bArr);
                                i13 = ((bArr[0] & 255) << 24) | ((bArr[c6] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255);
                                c6 = 1;
                                i12 = 4;
                            }
                            i6 = i13;
                        }
                    } else {
                        i6 = 0;
                    }
                    Integer valueOf = Integer.valueOf(i6);
                    if (!hashSet.contains(valueOf)) {
                        hashSet.add(valueOf);
                        AbstractC1193rw abstractC1193rw2 = c1018nw2.f13314b;
                        if (true != abstractC1193rw2.a()) {
                            num = null;
                        } else {
                            num = valueOf;
                        }
                        At a6 = Nx.f9528b.a(abstractC1193rw2, num);
                        Object obj3 = C0974mw.f13187m;
                        C1062ow c1062ow = new C1062ow(a6);
                        C0758hy c0758hy = (C0758hy) Tx.f10359b.c(a6);
                        Integer num3 = c0758hy.f12417f;
                        if (num3 != null && num3.intValue() != i6) {
                            throw new GeneralSecurityException("Wrong ID set for key with ID requirement");
                        }
                        if (obj3.equals(obj3)) {
                            i7 = 3;
                        } else if (C0974mw.f13188n.equals(obj3)) {
                            i7 = 4;
                        } else if (C0974mw.f13189o.equals(obj3)) {
                            i7 = 5;
                        } else {
                            throw new IllegalStateException("Unknown key status");
                        }
                        Fz z6 = Gz.z();
                        C1110q c1110q3 = c1110q;
                        C1504yz x2 = C1548zz.x();
                        x2.e();
                        ArrayList arrayList3 = arrayList;
                        C1548zz.C((C1548zz) x2.f8546l, c0758hy.f12413a);
                        x2.e();
                        C1548zz.D((C1548zz) x2.f8546l, c0758hy.f12415c);
                        x2.e();
                        C1548zz.E((C1548zz) x2.f8546l, c0758hy.f12416d);
                        z6.e();
                        Gz.B((Gz) z6.f8546l, (C1548zz) x2.b());
                        z6.e();
                        Gz.G((Gz) z6.f8546l, i7);
                        z6.e();
                        Gz.D((Gz) z6.f8546l, i6);
                        z6.e();
                        Gz.C((Gz) z6.f8546l, c0758hy.e);
                        Gz gz = (Gz) z6.b();
                        z5.e();
                        Hz.E((Hz) z5.f8546l, gz);
                        if (c1018nw2.f13313a) {
                            if (num2 == null) {
                                num2 = valueOf;
                            } else {
                                throw new GeneralSecurityException("Two primaries were set");
                            }
                        }
                        arrayList2.add(c1062ow);
                        c1110q = c1110q3;
                        arrayList = arrayList3;
                        c6 = 1;
                    } else {
                        throw new GeneralSecurityException(AbstractC1854a.n(i6, "Id ", " is used twice in the keyset"));
                    }
                } else {
                    throw new GeneralSecurityException("No ID was set (with withFixedId or withRandomId)");
                }
            }
            if (num2 != null) {
                int intValue = num2.intValue();
                z5.e();
                Hz.D((Hz) z5.f8546l, intValue);
                Hz hz = (Hz) z5.b();
                if (hz.x() > 0) {
                    return new Bt(hz, arrayList2, (Lx) wVar.f6886l);
                }
                throw new GeneralSecurityException("empty keyset");
            }
            throw new GeneralSecurityException("No primary was set");
        }
        throw new GeneralSecurityException("KeysetHandle.Builder#build must only be called once");
    }

    public void a(int i6) {
        if (i6 != 16 && i6 != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit AES keys are supported", Integer.valueOf(i6 * 8)));
        }
        this.f7414b = Integer.valueOf(i6);
    }

    public long b() {
        B b2 = (B) this.f7416d;
        if (b2 != null) {
            return b2.f7257n;
        }
        return -1L;
    }

    public void d(int i6) {
        if (i6 >= 10 && i6 <= 16) {
            this.f7415c = Integer.valueOf(i6);
            return;
        }
        throw new GeneralSecurityException(Up.j(i6, "Invalid tag size for AesCmacParameters: "));
    }

    public Iw e() {
        C1103pt c1103pt;
        C0857kA b2;
        Lw lw = (Lw) this.f7414b;
        if (lw != null && (c1103pt = (C1103pt) this.f7415c) != null) {
            if (lw.f9262a == ((C0857kA) c1103pt.f13715l).f12761a.length) {
                if (lw.a() && ((Integer) this.f7416d) == null) {
                    throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
                }
                if (!((Lw) this.f7414b).a() && ((Integer) this.f7416d) != null) {
                    throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
                }
                Gw gw = ((Lw) this.f7414b).f9264c;
                if (gw == Gw.f8490t) {
                    b2 = Ux.f10484a;
                } else if (gw == Gw.f8489s) {
                    b2 = Ux.a(((Integer) this.f7416d).intValue());
                } else if (gw == Gw.f8488r) {
                    b2 = Ux.b(((Integer) this.f7416d).intValue());
                } else {
                    throw new IllegalStateException("Unknown AesEaxParameters.Variant: ".concat(String.valueOf(((Lw) this.f7414b).f9264c)));
                }
                return new Iw((Lw) this.f7414b, (C1103pt) this.f7415c, b2, (Integer) this.f7416d);
            }
            throw new GeneralSecurityException("Key size mismatch");
        }
        throw new GeneralSecurityException("Cannot build without parameters and/or key material");
    }

    public Mw f() {
        C1103pt c1103pt;
        C0857kA b2;
        Ow ow = (Ow) this.f7414b;
        if (ow != null && (c1103pt = (C1103pt) this.f7415c) != null) {
            if (ow.f9675a == ((C0857kA) c1103pt.f13715l).f12761a.length) {
                if (ow.a() && ((Integer) this.f7416d) == null) {
                    throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
                }
                if (!((Ow) this.f7414b).a() && ((Integer) this.f7416d) != null) {
                    throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
                }
                C0974mw c0974mw = ((Ow) this.f7414b).f9676b;
                if (c0974mw == C0974mw.f13195u) {
                    b2 = Ux.f10484a;
                } else if (c0974mw == C0974mw.f13194t) {
                    b2 = Ux.a(((Integer) this.f7416d).intValue());
                } else if (c0974mw == C0974mw.f13193s) {
                    b2 = Ux.b(((Integer) this.f7416d).intValue());
                } else {
                    throw new IllegalStateException("Unknown AesGcmParameters.Variant: ".concat(String.valueOf(((Ow) this.f7414b).f9676b)));
                }
                return new Mw((Ow) this.f7414b, (C1103pt) this.f7415c, b2, (Integer) this.f7416d);
            }
            throw new GeneralSecurityException("Key size mismatch");
        }
        throw new GeneralSecurityException("Cannot build without parameters and/or key material");
    }

    public Pw g() {
        C1103pt c1103pt;
        C0857kA b2;
        Sw sw = (Sw) this.f7414b;
        if (sw != null && (c1103pt = (C1103pt) this.f7415c) != null) {
            if (sw.f10254a == ((C0857kA) c1103pt.f13715l).f12761a.length) {
                if (sw.a() && ((Integer) this.f7416d) == null) {
                    throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
                }
                if (!((Sw) this.f7414b).a() && ((Integer) this.f7416d) != null) {
                    throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
                }
                Gw gw = ((Sw) this.f7414b).f10255b;
                if (gw == Gw.f8493w) {
                    b2 = Ux.f10484a;
                } else if (gw == Gw.f8492v) {
                    b2 = Ux.a(((Integer) this.f7416d).intValue());
                } else if (gw == Gw.f8491u) {
                    b2 = Ux.b(((Integer) this.f7416d).intValue());
                } else {
                    throw new IllegalStateException("Unknown AesGcmSivParameters.Variant: ".concat(String.valueOf(((Sw) this.f7414b).f10255b)));
                }
                return new Pw((Sw) this.f7414b, (C1103pt) this.f7415c, b2, (Integer) this.f7416d);
            }
            throw new GeneralSecurityException("Key size mismatch");
        }
        throw new GeneralSecurityException("Cannot build without parameters and/or key material");
    }

    public C1152qy h() {
        C1103pt c1103pt;
        C0857kA a6;
        C1239sy c1239sy = (C1239sy) this.f7414b;
        if (c1239sy != null && (c1103pt = (C1103pt) this.f7415c) != null) {
            if (c1239sy.f14177a == ((C0857kA) c1103pt.f13715l).f12761a.length) {
                if (c1239sy.a() && ((Integer) this.f7416d) == null) {
                    throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
                }
                if (!((C1239sy) this.f7414b).a() && ((Integer) this.f7416d) != null) {
                    throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
                }
                Gw gw = ((C1239sy) this.f7414b).f14179c;
                if (gw == Gw.f8482E) {
                    a6 = Ux.f10484a;
                } else if (gw != Gw.f8481D && gw != Gw.f8480C) {
                    if (gw == Gw.f8479B) {
                        a6 = Ux.b(((Integer) this.f7416d).intValue());
                    } else {
                        throw new IllegalStateException("Unknown AesCmacParametersParameters.Variant: ".concat(String.valueOf(((C1239sy) this.f7414b).f14179c)));
                    }
                } else {
                    a6 = Ux.a(((Integer) this.f7416d).intValue());
                }
                return new C1152qy((C1239sy) this.f7414b, (C1103pt) this.f7415c, a6, (Integer) this.f7416d);
            }
            throw new GeneralSecurityException("Key size mismatch");
        }
        throw new GeneralSecurityException("Cannot build without parameters and/or key material");
    }

    public C1239sy i() {
        Integer num = (Integer) this.f7414b;
        if (num != null) {
            if (((Integer) this.f7415c) != null) {
                return new C1239sy(num.intValue(), ((Integer) this.f7415c).intValue(), (Gw) this.f7416d);
            }
            throw new GeneralSecurityException("tag size not set");
        }
        throw new GeneralSecurityException("key size not set");
    }

    public C1327uy j() {
        C1103pt c1103pt;
        C0857kA a6;
        C1547zy c1547zy = (C1547zy) this.f7414b;
        if (c1547zy != null && (c1103pt = (C1103pt) this.f7415c) != null) {
            if (c1547zy.f16009a == ((C0857kA) c1103pt.f13715l).f12761a.length) {
                if (c1547zy.a() && ((Integer) this.f7416d) == null) {
                    throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
                }
                if (!((C1547zy) this.f7414b).a() && ((Integer) this.f7416d) != null) {
                    throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
                }
                C1503yy c1503yy = ((C1547zy) this.f7414b).f16011c;
                if (c1503yy == C1503yy.e) {
                    a6 = Ux.f10484a;
                } else if (c1503yy != C1503yy.f15681d && c1503yy != C1503yy.f15680c) {
                    if (c1503yy == C1503yy.f15679b) {
                        a6 = Ux.b(((Integer) this.f7416d).intValue());
                    } else {
                        throw new IllegalStateException("Unknown HmacParameters.Variant: ".concat(String.valueOf(((C1547zy) this.f7414b).f16011c)));
                    }
                } else {
                    a6 = Ux.a(((Integer) this.f7416d).intValue());
                }
                return new C1327uy((C1547zy) this.f7414b, (C1103pt) this.f7415c, a6, (Integer) this.f7416d);
            }
            throw new GeneralSecurityException("Key size mismatch");
        }
        throw new GeneralSecurityException("Cannot build without parameters and/or key material");
    }

    public Object k() {
        Class cls;
        boolean z5;
        int i6 = AbstractC1325uw.f14913a;
        try {
            cls = Sx.f10256b.a();
        } catch (GeneralSecurityException unused) {
            cls = null;
        }
        if (cls != null) {
            int i7 = AbstractC1413ww.f15243a;
            Hz hz = (Hz) this.f7414b;
            int y5 = hz.y();
            int i8 = 0;
            boolean z6 = false;
            boolean z7 = true;
            for (Gz gz : hz.C()) {
                if (gz.F() == 3) {
                    if (gz.E()) {
                        if (gz.A() != Uz.UNKNOWN_PREFIX) {
                            if (gz.F() != 2) {
                                if (gz.x() == y5) {
                                    if (!z6) {
                                        z6 = true;
                                    } else {
                                        throw new GeneralSecurityException("keyset contains multiple primary keys");
                                    }
                                }
                                if (gz.y().y() != 4) {
                                    z5 = false;
                                } else {
                                    z5 = true;
                                }
                                z7 &= z5;
                                i8++;
                            } else {
                                throw new GeneralSecurityException(String.format("key %d has unknown status", Integer.valueOf(gz.x())));
                            }
                        } else {
                            throw new GeneralSecurityException(String.format("key %d has unknown prefix", Integer.valueOf(gz.x())));
                        }
                    } else {
                        throw new GeneralSecurityException(String.format("key %d has no key data", Integer.valueOf(gz.x())));
                    }
                }
            }
            if (i8 != 0) {
                if (!z6 && !z7) {
                    throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
                }
                C0031n c0031n = new C0031n(cls);
                if (((HashMap) c0031n.f430m) != null) {
                    c0031n.f433p = (Lx) this.f7416d;
                    int i9 = 0;
                    while (true) {
                        List list = (List) this.f7415c;
                        if (i9 < list.size()) {
                            Gz A5 = hz.A(i9);
                            if (A5.F() == 3) {
                                C1062ow c1062ow = (C1062ow) list.get(i9);
                                if (c1062ow != null) {
                                    try {
                                        Object b2 = Sx.f10256b.b(c1062ow.f13478a, cls);
                                        if (A5.x() == hz.y()) {
                                            c0031n.E(b2, A5, true);
                                        } else {
                                            c0031n.E(b2, A5, false);
                                        }
                                    } catch (GeneralSecurityException e) {
                                        throw new GeneralSecurityException("Unable to get primitive " + cls.toString() + " for key of type " + A5.y().B() + ", see https://developers.google.com/tink/faq/registration_errors", e);
                                    }
                                } else {
                                    throw new GeneralSecurityException("Key parsing of key with index " + i9 + " and type_url " + A5.y().B() + " failed, unable to get primitive");
                                }
                            }
                            i9++;
                        } else {
                            HashMap hashMap = (HashMap) c0031n.f430m;
                            if (hashMap != null) {
                                C0670fy c0670fy = (C0670fy) c0031n.f432o;
                                Lx lx = (Lx) c0031n.f433p;
                                Class cls2 = (Class) c0031n.f429l;
                                Bt bt = new Bt(hashMap, c0670fy, lx, cls2);
                                c0031n.f430m = null;
                                int i10 = AbstractC1325uw.f14913a;
                                HashMap hashMap2 = ((C0626ey) Sx.f10256b.f10257a.get()).f12076b;
                                if (hashMap2.containsKey(InterfaceC0756hw.class)) {
                                    InterfaceC0714gy interfaceC0714gy = (InterfaceC0714gy) hashMap2.get(InterfaceC0756hw.class);
                                    if (cls2.equals(interfaceC0714gy.b()) && interfaceC0714gy.b().equals(cls2)) {
                                        return interfaceC0714gy.a(bt);
                                    }
                                    throw new GeneralSecurityException("Input primitive type of the wrapper doesn't match the type of primitives in the provided PrimitiveSet");
                                }
                                throw new GeneralSecurityException("No wrapper found for ".concat(InterfaceC0756hw.class.toString()));
                            }
                            throw new IllegalStateException("build cannot be called twice");
                        }
                    }
                } else {
                    throw new IllegalStateException("setAnnotations cannot be called after build");
                }
            } else {
                throw new GeneralSecurityException("keyset must contain at least one ENABLED key");
            }
        } else {
            throw new GeneralSecurityException("No wrapper found for ".concat(InterfaceC0756hw.class.getName()));
        }
    }

    /* JADX WARN: Type inference failed for: r11v2, types: [com.google.android.gms.internal.ads.ou, com.google.android.gms.internal.ads.lu] */
    public void l(InterfaceC0447at interfaceC0447at, Uri uri, Map map, long j6, long j7, JF jf) {
        Iterable bu;
        boolean z5;
        boolean z6 = true;
        B b2 = new B(interfaceC0447at, j6, j7);
        this.f7416d = b2;
        if (((F) this.f7415c) != null) {
            return;
        }
        F[] a6 = ((I) this.f7414b).a(uri, map);
        int length = a6.length;
        C1104pu c1104pu = AbstractC1191ru.f14031l;
        ?? abstractC0928lu = new AbstractC0928lu(length);
        if (length == 1) {
            this.f7415c = a6[0];
        } else {
            int i6 = 0;
            while (true) {
                if (i6 >= length) {
                    break;
                }
                F f6 = a6[i6];
                try {
                } catch (EOFException unused) {
                    if (((F) this.f7415c) != null || b2.f7257n == j6) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                } catch (Throwable th) {
                    if (((F) this.f7415c) == null && b2.f7257n != j6) {
                        z6 = false;
                    }
                    K.W(z6);
                    b2.f7259p = 0;
                    throw th;
                }
                if (f6.k(b2)) {
                    this.f7415c = f6;
                    b2.f7259p = 0;
                    break;
                }
                abstractC0928lu.c(f6.j());
                if (((F) this.f7415c) != null || b2.f7257n == j6) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                K.W(z5);
                b2.f7259p = 0;
                i6++;
            }
            if (((F) this.f7415c) == null) {
                Iu n2 = AbstractC1191ru.n(a6);
                C1375w1 c1375w1 = new C1375w1(23);
                if (AbstractC1854a.v(n2)) {
                    bu = new Au(n2, c1375w1);
                } else {
                    bu = new Bu(n2, c1375w1);
                }
                Iterator it = bu.iterator();
                StringBuilder sb = new StringBuilder();
                At.B(sb, it, ", ");
                String o5 = AbstractC1854a.o("None of the available extractors (", sb.toString(), ") could read the stream.");
                Iu f7 = abstractC0928lu.f();
                C1303ua c1303ua = new C1303ua(o5, null, false, 1);
                AbstractC1191ru.m(f7);
                throw c1303ua;
            }
        }
        ((F) this.f7415c).i(jf);
    }

    public String toString() {
        switch (this.f7413a) {
            case 0:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.f7414b);
                sb.append('{');
                C1049oj c1049oj = (C1049oj) ((C1049oj) this.f7415c).f13420m;
                String str = "";
                while (c1049oj != null) {
                    Object obj = c1049oj.f13419l;
                    sb.append(str);
                    if (obj != null && obj.getClass().isArray()) {
                        sb.append((CharSequence) Arrays.deepToString(new Object[]{obj}), 1, r3.length() - 1);
                    } else {
                        sb.append(obj);
                    }
                    c1049oj = (C1049oj) c1049oj.f13420m;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            case 1:
                int i6 = AbstractC1413ww.f15243a;
                Iz x2 = Lz.x();
                Hz hz = (Hz) this.f7414b;
                int y5 = hz.y();
                x2.e();
                Lz.y((Lz) x2.f8546l, y5);
                for (Gz gz : hz.C()) {
                    Jz x5 = Kz.x();
                    String B5 = gz.y().B();
                    x5.e();
                    Kz.y((Kz) x5.f8546l, B5);
                    int F4 = gz.F();
                    x5.e();
                    Kz.B((Kz) x5.f8546l, F4);
                    Uz A5 = gz.A();
                    x5.e();
                    Kz.z((Kz) x5.f8546l, A5);
                    int x6 = gz.x();
                    x5.e();
                    Kz.A((Kz) x5.f8546l, x6);
                    Kz kz = (Kz) x5.b();
                    x2.e();
                    Lz.z((Lz) x2.f8546l, kz);
                }
                return ((Lz) x2.b()).toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ Bt(int i6) {
        this.f7413a = i6;
        this.f7414b = null;
        this.f7415c = null;
        this.f7416d = null;
    }

    public Bt(I i6) {
        this.f7413a = 10;
        this.f7414b = i6;
    }

    public /* synthetic */ Bt(Hz hz, ArrayList arrayList, Lx lx) {
        this.f7413a = 1;
        this.f7414b = hz;
        this.f7415c = arrayList;
        this.f7416d = lx;
    }

    public /* synthetic */ Bt(HashMap hashMap, C0670fy c0670fy, Lx lx, Class cls) {
        this.f7413a = 5;
        this.f7414b = hashMap;
        this.f7415c = c0670fy;
        this.f7416d = lx;
    }

    public Bt(Hz hz, List list) {
        this.f7413a = 1;
        this.f7414b = hz;
        this.f7415c = list;
        this.f7416d = Lx.f9265b;
    }

    public Bt(String str) {
        this.f7413a = 0;
        C1049oj c1049oj = new C1049oj(29);
        this.f7415c = c1049oj;
        this.f7416d = c1049oj;
        this.f7414b = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.android.gms.internal.ads.xE, java.lang.Object, com.google.android.gms.internal.ads.lh] */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.google.android.gms.internal.ads.yh, java.lang.Object] */
    public Bt(InterfaceC0609eh[] interfaceC0609ehArr) {
        this.f7413a = 9;
        ?? abstractC0915lh = new AbstractC0915lh();
        abstractC0915lh.f15292m = 0;
        abstractC0915lh.f15294o = 0;
        abstractC0915lh.f15295p = 0;
        byte[] bArr = AbstractC1230sp.f14162f;
        abstractC0915lh.f15293n = bArr;
        abstractC0915lh.f15296q = bArr;
        ?? obj = new Object();
        obj.f15606c = 1.0f;
        obj.f15607d = 1.0f;
        Ig ig = Ig.e;
        obj.e = ig;
        obj.f15608f = ig;
        obj.g = ig;
        obj.f15609h = ig;
        ByteBuffer byteBuffer = InterfaceC0609eh.f12033a;
        obj.f15612k = byteBuffer;
        obj.f15613l = byteBuffer.asShortBuffer();
        obj.f15614m = byteBuffer;
        obj.f15605b = -1;
        this.f7414b = r3;
        System.arraycopy(interfaceC0609ehArr, 0, r3, 0, 0);
        this.f7415c = abstractC0915lh;
        this.f7416d = obj;
        InterfaceC0609eh[] interfaceC0609ehArr2 = {abstractC0915lh, obj};
    }
}
