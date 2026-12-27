package com.google.android.gms.internal.ads;

import B1.C0031n;
import W1.InterfaceC0137b;
import android.content.Context;
import android.os.DeadObjectException;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.google.android.gms.ads.internal.util.C0245n;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.lang.reflect.Constructor;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.oj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1049oj implements Y1, R3, InterfaceC0137b, G1.c, Qv, Vs, InterfaceC1075p8, InterfaceC0402Ye, Fv, InterfaceC0786ij, InterfaceC0881kr, InterfaceC0880kq, InterfaceC1531zi {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f13418k;

    /* renamed from: l, reason: collision with root package name */
    public Object f13419l;

    /* renamed from: m, reason: collision with root package name */
    public Object f13420m;

    public /* synthetic */ C1049oj(int i6, Object obj, Object obj2) {
        this.f13418k = i6;
        this.f13419l = obj;
        this.f13420m = obj2;
    }

    @Override // W1.InterfaceC0137b
    public void O(int i6) {
        ((C0264Cd) this.f13419l).c(new RuntimeException(Up.j(i6, "onConnectionSuspended: ")));
    }

    @Override // W1.InterfaceC0137b
    public void Q() {
        try {
            ((C0264Cd) this.f13419l).b((B9) ((C0767i6) ((Z0.l) this.f13420m).f4263k).u());
        } catch (DeadObjectException e) {
            ((C0264Cd) this.f13419l).c(e);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0786ij
    public void a(boolean z5, Context context, Lh lh) {
        Exception exc;
        C0747hn c0747hn = (C0747hn) this.f13420m;
        C1536zn c1536zn = (C1536zn) this.f13419l;
        c1536zn.getClass();
        Object obj = c0747hn.f12393b;
        try {
            ((Rq) obj).b(z5);
            if (((E1.a) c1536zn.f15909d).f1052m < ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.f14703z0)).intValue()) {
                try {
                    ((Rq) obj).f10023a.g0();
                    return;
                } finally {
                }
            } else {
                try {
                    ((Rq) obj).f10023a.e3(new d2.b(context));
                    return;
                } finally {
                }
            }
        } catch (Kq e) {
            E1.k.g("Cannot show interstitial.");
            throw new Exception(e.getCause());
        }
        E1.k.g("Cannot show interstitial.");
        throw new Exception(e.getCause());
    }

    @Override // com.google.android.gms.internal.ads.Fv, com.google.android.gms.internal.ads.Lt
    /* renamed from: b */
    public W2.a mo5b() {
        Qq qq = (Qq) this.f13419l;
        C0393Xb c0393Xb = (C0393Xb) this.f13420m;
        qq.getClass();
        long longValue = ((Long) B1.r.f441d.f444c.a(AbstractC1293u7.Da)).longValue();
        C1271tm c1271tm = (C1271tm) qq.f9902n;
        synchronized (c1271tm) {
            if (c1271tm.f14334l) {
                return At.a0(c1271tm.f14333k, longValue, TimeUnit.MILLISECONDS, c1271tm.f14339q);
            }
            c1271tm.f14334l = true;
            c1271tm.f14341s = c0393Xb;
            c1271tm.c();
            W2.a a02 = At.a0(c1271tm.f14333k, longValue, TimeUnit.MILLISECONDS, c1271tm.f14339q);
            a02.a(new RunnableC0746hm(2, c1271tm), AbstractC0257Bd.f7313f);
            return a02;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:204:0x03a7, code lost:
    
        r0.addAll(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x0122, code lost:
    
        if (")".equals(com.google.android.gms.internal.ads.C1464y2.a(r7, r9)) == false) goto L38;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x03f6  */
    /* JADX WARN: Type inference failed for: r13v21, types: [com.google.android.gms.internal.ads.z2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v8, types: [int, boolean] */
    @Override // com.google.android.gms.internal.ads.Y1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c(int i6, int i7, C0413a2 c0413a2, byte[] bArr) {
        A2 a22;
        String str;
        boolean z5;
        String str2;
        boolean z6;
        String sb;
        char c6;
        boolean z7;
        C1049oj c1049oj = this;
        int i8 = -1;
        int i9 = 1;
        C0660fo c0660fo = (C0660fo) c1049oj.f13419l;
        c0660fo.g(i6 + i7, bArr);
        c0660fo.i(i6);
        ArrayList arrayList = new ArrayList();
        try {
            int i10 = c0660fo.f12172b;
            Charset charset = AbstractC1498yt.f15670c;
            String G4 = c0660fo.G(charset);
            String str3 = null;
            if (G4 != null && G4.startsWith("WEBVTT")) {
                while (!TextUtils.isEmpty(c0660fo.G(AbstractC1498yt.f15670c))) {
                    c1049oj = this;
                }
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    ?? r6 = 0;
                    int i11 = -1;
                    int i12 = 0;
                    while (i11 == i8) {
                        i12 = c0660fo.f12172b;
                        String G5 = c0660fo.G(AbstractC1498yt.f15670c);
                        if (G5 == null) {
                            i11 = 0;
                        } else if ("STYLE".equals(G5)) {
                            i11 = 2;
                        } else if (G5.startsWith("NOTE")) {
                            i11 = 1;
                        } else {
                            i11 = 3;
                        }
                    }
                    c0660fo.i(i12);
                    if (i11 != 0) {
                        if (i11 == i9) {
                            do {
                            } while (!TextUtils.isEmpty(c0660fo.G(AbstractC1498yt.f15670c)));
                        } else {
                            if (i11 == 2) {
                                if (arrayList2.isEmpty()) {
                                    c0660fo.G(AbstractC1498yt.f15670c);
                                    C1464y2 c1464y2 = (C1464y2) c1049oj.f13420m;
                                    StringBuilder sb2 = c1464y2.f15500b;
                                    sb2.setLength(0);
                                    int i13 = c0660fo.f12172b;
                                    do {
                                    } while (!TextUtils.isEmpty(c0660fo.G(AbstractC1498yt.f15670c)));
                                    byte[] bArr2 = c0660fo.f12171a;
                                    int i14 = c0660fo.f12172b;
                                    C0660fo c0660fo2 = c1464y2.f15499a;
                                    c0660fo2.g(i14, bArr2);
                                    c0660fo2.i(i13);
                                    ArrayList arrayList3 = new ArrayList();
                                    while (true) {
                                        C1464y2.b(c0660fo2);
                                        if (c0660fo2.n() >= 5 && "::cue".equals(c0660fo2.a(5, AbstractC1498yt.f15670c))) {
                                            int i15 = c0660fo2.f12172b;
                                            String a6 = C1464y2.a(c0660fo2, sb2);
                                            if (a6 != null) {
                                                if ("{".equals(a6)) {
                                                    c0660fo2.i(i15);
                                                    str2 = "";
                                                } else {
                                                    if ("(".equals(a6)) {
                                                        int i16 = c0660fo2.f12172b;
                                                        int i17 = c0660fo2.f12173c;
                                                        boolean z8 = false;
                                                        while (i16 < i17 && !z8) {
                                                            int i18 = i16 + 1;
                                                            if (((char) c0660fo2.f12171a[i16]) == ')') {
                                                                z5 = true;
                                                            } else {
                                                                z5 = false;
                                                            }
                                                            i16 = i18;
                                                            z8 = z5;
                                                        }
                                                        str = c0660fo2.a((i16 + i8) - c0660fo2.f12172b, AbstractC1498yt.f15670c).trim();
                                                    } else {
                                                        str = str3;
                                                    }
                                                    str2 = str;
                                                }
                                                if (str2 == 0 || !"{".equals(C1464y2.a(c0660fo2, sb2))) {
                                                    break;
                                                }
                                                ?? obj = new Object();
                                                obj.f15719a = "";
                                                obj.f15720b = "";
                                                obj.f15721c = Collections.EMPTY_SET;
                                                obj.f15722d = "";
                                                obj.e = str3;
                                                obj.g = r6;
                                                obj.f15725i = r6;
                                                obj.f15726j = i8;
                                                obj.f15727k = i8;
                                                obj.f15728l = i8;
                                                obj.f15729m = i8;
                                                obj.f15731o = i8;
                                                obj.f15732p = r6;
                                                if (!"".equals(str2)) {
                                                    int indexOf = str2.indexOf(91);
                                                    String str4 = str2;
                                                    if (indexOf != i8) {
                                                        Matcher matcher = C1464y2.f15497c.matcher(str2.substring(indexOf));
                                                        if (matcher.matches()) {
                                                            String group = matcher.group(i9);
                                                            group.getClass();
                                                            obj.f15722d = group;
                                                        }
                                                        str4 = str2.substring(r6, indexOf);
                                                    }
                                                    int i19 = AbstractC1230sp.f14158a;
                                                    String[] split = str4.split("\\.", i8);
                                                    String str5 = split[r6];
                                                    int indexOf2 = str5.indexOf(35);
                                                    if (indexOf2 != i8) {
                                                        obj.f15720b = str5.substring(r6, indexOf2);
                                                        obj.f15719a = str5.substring(indexOf2 + i9);
                                                    } else {
                                                        obj.f15720b = str5;
                                                    }
                                                    int length = split.length;
                                                    if (length > i9) {
                                                        obj.f15721c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(split, i9, length)));
                                                    }
                                                    str3 = null;
                                                }
                                                boolean z9 = false;
                                                while (!z9) {
                                                    int i20 = c0660fo2.f12172b;
                                                    String a7 = C1464y2.a(c0660fo2, sb2);
                                                    if (a7 == null || "}".equals(a7)) {
                                                        z6 = true;
                                                    } else {
                                                        z6 = false;
                                                    }
                                                    if (!z6) {
                                                        c0660fo2.i(i20);
                                                        C1464y2.b(c0660fo2);
                                                        String c7 = C1464y2.c(c0660fo2, sb2);
                                                        if (!"".equals(c7) && ":".equals(C1464y2.a(c0660fo2, sb2))) {
                                                            C1464y2.b(c0660fo2);
                                                            StringBuilder sb3 = new StringBuilder();
                                                            boolean z10 = false;
                                                            while (true) {
                                                                if (!z10) {
                                                                    int i21 = c0660fo2.f12172b;
                                                                    boolean z11 = z10;
                                                                    String a8 = C1464y2.a(c0660fo2, sb2);
                                                                    if (a8 == null) {
                                                                        sb = null;
                                                                        break;
                                                                    } else if (!"}".equals(a8) && !";".equals(a8)) {
                                                                        sb3.append(a8);
                                                                        z10 = z11;
                                                                    } else {
                                                                        c0660fo2.i(i21);
                                                                        z10 = true;
                                                                    }
                                                                } else {
                                                                    sb = sb3.toString();
                                                                    break;
                                                                }
                                                            }
                                                            if (sb != null && !"".equals(sb)) {
                                                                int i22 = c0660fo2.f12172b;
                                                                String a9 = C1464y2.a(c0660fo2, sb2);
                                                                if (!";".equals(a9)) {
                                                                    if ("}".equals(a9)) {
                                                                        c0660fo2.i(i22);
                                                                    }
                                                                }
                                                                if ("color".equals(c7)) {
                                                                    obj.f15723f = Zj.a(sb, true);
                                                                    obj.g = true;
                                                                } else if ("background-color".equals(c7)) {
                                                                    obj.f15724h = Zj.a(sb, true);
                                                                    obj.f15725i = true;
                                                                } else if ("ruby-position".equals(c7)) {
                                                                    if ("over".equals(sb)) {
                                                                        obj.f15731o = 1;
                                                                    } else if ("under".equals(sb)) {
                                                                        obj.f15731o = 2;
                                                                    }
                                                                } else if ("text-combine-upright".equals(c7)) {
                                                                    if ("all".equals(sb) || sb.startsWith("digits")) {
                                                                        z7 = true;
                                                                    } else {
                                                                        z7 = false;
                                                                    }
                                                                    obj.f15732p = z7;
                                                                } else if ("text-decoration".equals(c7)) {
                                                                    if ("underline".equals(sb)) {
                                                                        obj.f15726j = 1;
                                                                    }
                                                                } else if ("font-family".equals(c7)) {
                                                                    obj.e = L.j(sb);
                                                                } else if ("font-weight".equals(c7)) {
                                                                    if ("bold".equals(sb)) {
                                                                        obj.f15727k = 1;
                                                                    }
                                                                } else if ("font-style".equals(c7)) {
                                                                    if ("italic".equals(sb)) {
                                                                        obj.f15728l = 1;
                                                                    }
                                                                } else if ("font-size".equals(c7)) {
                                                                    Matcher matcher2 = C1464y2.f15498d.matcher(L.j(sb));
                                                                    if (!matcher2.matches()) {
                                                                        AbstractC0821jb.x("Invalid font-size: '" + sb + "'.");
                                                                    } else {
                                                                        String group2 = matcher2.group(2);
                                                                        group2.getClass();
                                                                        int hashCode = group2.hashCode();
                                                                        if (hashCode != 37) {
                                                                            if (hashCode != 3240) {
                                                                                if (hashCode == 3592 && group2.equals("px")) {
                                                                                    c6 = 0;
                                                                                    if (c6 == 0) {
                                                                                        i9 = 1;
                                                                                        if (c6 != 1) {
                                                                                            if (c6 == 2) {
                                                                                                obj.f15729m = 3;
                                                                                            } else {
                                                                                                throw new IllegalStateException();
                                                                                            }
                                                                                        } else {
                                                                                            obj.f15729m = 2;
                                                                                        }
                                                                                    } else {
                                                                                        i9 = 1;
                                                                                        obj.f15729m = 1;
                                                                                    }
                                                                                    String group3 = matcher2.group(i9);
                                                                                    group3.getClass();
                                                                                    obj.f15730n = Float.parseFloat(group3);
                                                                                    str3 = a7;
                                                                                    z9 = z6;
                                                                                }
                                                                                c6 = 65535;
                                                                                if (c6 == 0) {
                                                                                }
                                                                                String group32 = matcher2.group(i9);
                                                                                group32.getClass();
                                                                                obj.f15730n = Float.parseFloat(group32);
                                                                                str3 = a7;
                                                                                z9 = z6;
                                                                            } else {
                                                                                if (group2.equals("em")) {
                                                                                    c6 = 1;
                                                                                    if (c6 == 0) {
                                                                                    }
                                                                                    String group322 = matcher2.group(i9);
                                                                                    group322.getClass();
                                                                                    obj.f15730n = Float.parseFloat(group322);
                                                                                    str3 = a7;
                                                                                    z9 = z6;
                                                                                }
                                                                                c6 = 65535;
                                                                                if (c6 == 0) {
                                                                                }
                                                                                String group3222 = matcher2.group(i9);
                                                                                group3222.getClass();
                                                                                obj.f15730n = Float.parseFloat(group3222);
                                                                                str3 = a7;
                                                                                z9 = z6;
                                                                            }
                                                                        } else {
                                                                            if (group2.equals("%")) {
                                                                                c6 = 2;
                                                                                if (c6 == 0) {
                                                                                }
                                                                                String group32222 = matcher2.group(i9);
                                                                                group32222.getClass();
                                                                                obj.f15730n = Float.parseFloat(group32222);
                                                                                str3 = a7;
                                                                                z9 = z6;
                                                                            }
                                                                            c6 = 65535;
                                                                            if (c6 == 0) {
                                                                            }
                                                                            String group322222 = matcher2.group(i9);
                                                                            group322222.getClass();
                                                                            obj.f15730n = Float.parseFloat(group322222);
                                                                            str3 = a7;
                                                                            z9 = z6;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            i9 = 1;
                                                            str3 = a7;
                                                            z9 = z6;
                                                        }
                                                    }
                                                    str3 = a7;
                                                    z9 = z6;
                                                }
                                                if ("}".equals(str3)) {
                                                    arrayList3.add(obj);
                                                }
                                                i8 = -1;
                                                r6 = 0;
                                                str3 = null;
                                            }
                                        }
                                        str2 = str3;
                                        if (str2 == 0) {
                                            break;
                                        } else {
                                            break;
                                        }
                                    }
                                }
                                throw new IllegalArgumentException("A style block was found after the first cue.");
                            }
                            Pattern pattern = G2.f8259a;
                            Charset charset2 = AbstractC1498yt.f15670c;
                            String G6 = c0660fo.G(charset2);
                            if (G6 != null) {
                                Pattern pattern2 = G2.f8259a;
                                Matcher matcher3 = pattern2.matcher(G6);
                                if (!matcher3.matches()) {
                                    String G7 = c0660fo.G(charset2);
                                    if (G7 != null) {
                                        Matcher matcher4 = pattern2.matcher(G7);
                                        if (matcher4.matches()) {
                                            a22 = G2.c(G6.trim(), matcher4, c0660fo, arrayList);
                                        }
                                    }
                                } else {
                                    a22 = G2.c(null, matcher3, c0660fo, arrayList);
                                }
                                if (a22 != null) {
                                    arrayList2.add(a22);
                                }
                            }
                            a22 = null;
                            if (a22 != null) {
                            }
                            c1049oj = this;
                            i8 = -1;
                            str3 = null;
                        }
                    } else {
                        L.r(new Qq(arrayList2), c0413a2);
                        return;
                    }
                }
            } else {
                c0660fo.i(i10);
                throw C1303ua.a(null, "Expected WEBVTT. Got ".concat(String.valueOf(c0660fo.G(charset))));
            }
        } catch (C1303ua e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // G1.c
    public void d(D1.g gVar) {
        InterfaceC0282Fa interfaceC0282Fa = (InterfaceC0282Fa) this.f13419l;
        try {
            String canonicalName = ((G1.a) this.f13420m).getClass().getCanonicalName();
            int i6 = gVar.f861b;
            String str = (String) gVar.f862c;
            E1.k.d(canonicalName + "failed to load mediation ad: ErrorCode = " + i6 + ". ErrorMessage = " + str + ". ErrorDomain = " + ((String) gVar.f863d));
            interfaceC0282Fa.n2(gVar.d());
            interfaceC0282Fa.X0(i6, str);
            interfaceC0282Fa.y(i6);
        } catch (RemoteException unused) {
            E1.k.f();
        }
    }

    @Override // com.google.android.gms.internal.ads.Y1
    /* renamed from: e, reason: collision with other method in class */
    public /* synthetic */ void mo9e() {
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.android.gms.internal.ads.Yj, android.view.View$OnClickListener, com.google.android.gms.internal.ads.x5] */
    @Override // com.google.android.gms.internal.ads.InterfaceC1075p8, A1.f
    public void f() {
        Iu iu = Nj.f9469z;
        ?? r12 = (AbstractBinderC1423x5) this.f13419l;
        Map o5 = r12.o();
        if (o5 != null) {
            int i6 = iu.f8797n;
            int i7 = 0;
            while (i7 < i6) {
                Object obj = o5.get((String) iu.get(i7));
                i7++;
                if (obj != null) {
                    r12.onClick((ViewGroup) this.f13420m);
                    return;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0880kq
    public /* bridge */ /* synthetic */ W2.a g(C0339Ob c0339Ob, Yi yi) {
        return o(c0339Ob, yi, null);
    }

    public F h(Object... objArr) {
        Constructor b2;
        synchronized (((AtomicBoolean) this.f13420m)) {
            if (!((AtomicBoolean) this.f13420m).get()) {
                try {
                    b2 = ((C) this.f13419l).b();
                } catch (ClassNotFoundException unused) {
                    ((AtomicBoolean) this.f13420m).set(true);
                } catch (Exception e) {
                    throw new RuntimeException("Error instantiating extension", e);
                }
            }
            b2 = null;
        }
        if (b2 == null) {
            return null;
        }
        try {
            return (F) b2.newInstance(objArr);
        } catch (Exception e4) {
            throw new IllegalStateException("Unexpected error creating extractor", e4);
        }
    }

    public void i(InterfaceC0837jr interfaceC0837jr) {
        CallableC1262td callableC1262td = new CallableC1262td(4, (Gm) this.f13419l);
        Wv wv = (Wv) this.f13420m;
        W2.a c6 = ((C0250Ad) wv).c(callableC1262td);
        c6.a(new Rv(0, c6, new Hm(interfaceC0837jr, 0)), wv);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0880kq
    public Object j() {
        InterfaceC1442xh interfaceC1442xh;
        synchronized (this) {
            interfaceC1442xh = (InterfaceC1442xh) this.f13420m;
        }
        return interfaceC1442xh;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1531zi, com.google.android.gms.internal.ads.Ul
    /* renamed from: k */
    public void mo1k(Object obj) {
        C0925lr c0925lr = (C0925lr) this.f13419l;
        ((InterfaceC1232sr) obj).H((EnumC1057or) c0925lr.f13029k, c0925lr.f13030l, (Throwable) this.f13420m);
    }

    @Override // com.google.android.gms.internal.ads.Qv
    /* renamed from: l */
    public void mo6l(Object obj) {
        switch (this.f13418k) {
            case 9:
                ((InterfaceC0278Ed) this.f13419l).k(obj);
                return;
            case 13:
                AbstractC0257Bd.e.execute(new G4(21, (Zg) this.f13420m));
                ((C0031n) this.f13419l).mo6l((Sg) obj);
                return;
            case 17:
                ((InterfaceC0306Ie) obj).K0((String) this.f13419l, (InterfaceC0944m9) this.f13420m);
                return;
            case 19:
                ((Il) obj).f8760x = true;
                ((Vl) this.f13420m).f10704n.b((String) this.f13419l);
                return;
            case C0898l7.zzm /* 21 */:
                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) obj;
                try {
                    boolean booleanValue = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14513S1)).booleanValue();
                    InterfaceC0780ic interfaceC0780ic = (InterfaceC0780ic) this.f13419l;
                    if (booleanValue) {
                        interfaceC0780ic.q3(parcelFileDescriptor, (C0910lc) this.f13420m);
                    } else {
                        interfaceC0780ic.K(parcelFileDescriptor);
                    }
                    return;
                } catch (RemoteException unused) {
                    com.google.android.gms.ads.internal.util.E.l();
                    return;
                }
            default:
                synchronized (((C1039oG) this.f13420m)) {
                    C1039oG c1039oG = (C1039oG) this.f13420m;
                    c1039oG.f13370o = null;
                    ((ArrayDeque) c1039oG.f13369n).addFirst((C0574dq) this.f13419l);
                    C1039oG c1039oG2 = (C1039oG) this.f13420m;
                    if (c1039oG2.f13366k == 1) {
                        c1039oG2.f();
                    }
                }
                return;
        }
    }

    public synchronized W2.a o(C0339Ob c0339Ob, Yi yi, InterfaceC1442xh interfaceC1442xh) {
        this.f13420m = interfaceC1442xh;
        if (((C0910lc) c0339Ob.f9613l) != null) {
            C0653fh e = interfaceC1442xh.e();
            return e.a(e.c(At.Q((C0910lc) c0339Ob.f9613l)));
        }
        return ((C1010no) this.f13419l).a(c0339Ob, yi, interfaceC1442xh);
    }

    public void p(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            ((ConcurrentHashMap) this.f13419l).put(str, str2);
        }
    }

    public void q() {
        ((C0875kl) this.f13420m).f12834b.execute(new RunnableC0831jl(this, 0));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.android.gms.internal.ads.x5, android.view.View$OnTouchListener] */
    @Override // com.google.android.gms.internal.ads.InterfaceC1075p8
    public void r(MotionEvent motionEvent) {
        ((AbstractBinderC1423x5) this.f13419l).onTouch(null, motionEvent);
    }

    @Override // com.google.android.gms.internal.ads.Qv
    public void w(Throwable th) {
        String message;
        switch (this.f13418k) {
            case 9:
                ((InterfaceC0271Dd) this.f13420m).mo3b();
                return;
            case 13:
                AbstractC0257Bd.e.execute(new G4(21, (Zg) this.f13420m));
                ((C0031n) this.f13419l).w(th);
                return;
            case 17:
            case 19:
                return;
            case C0898l7.zzm /* 21 */:
                try {
                    InterfaceC0780ic interfaceC0780ic = (InterfaceC0780ic) this.f13419l;
                    B1.A0 e = K.e(th);
                    if (At.k(th.getMessage())) {
                        message = e.f290l;
                    } else {
                        message = th.getMessage();
                    }
                    interfaceC0780ic.S(new C0245n(message, e.f289k));
                    return;
                } catch (RemoteException unused) {
                    com.google.android.gms.ads.internal.util.E.l();
                    return;
                }
            default:
                synchronized (((C1039oG) this.f13420m)) {
                    ((C1039oG) this.f13420m).f13370o = null;
                }
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0402Ye
    public void y(String str, int i6, String str2, boolean z5) {
        Xj xj = (Xj) this.f13419l;
        xj.getClass();
        HashMap hashMap = new HashMap();
        hashMap.put("messageType", "validatorHtmlLoaded");
        hashMap.put("id", (String) ((Map) this.f13420m).get("id"));
        xj.f10947b.b(hashMap);
    }

    public C1049oj(Context context) {
        this.f13418k = 4;
        this.f13420m = context;
        this.f13419l = null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.android.gms.internal.ads.Yj, com.google.android.gms.internal.ads.x5] */
    @Override // com.google.android.gms.internal.ads.InterfaceC1075p8
    public JSONObject e() {
        return ((AbstractBinderC1423x5) this.f13419l).p();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1049oj(Yj yj, ViewGroup viewGroup) {
        this.f13418k = 15;
        this.f13419l = (AbstractBinderC1423x5) yj;
        this.f13420m = viewGroup;
    }

    public C1049oj(C1010no c1010no) {
        this.f13418k = 25;
        this.f13419l = c1010no;
    }

    public C1049oj(Qq qq) {
        this.f13418k = 28;
        this.f13420m = qq;
    }

    public /* synthetic */ C1049oj(Object obj, Object obj2, int i6, boolean z5) {
        this.f13418k = i6;
        this.f13419l = obj2;
        this.f13420m = obj;
    }

    public C1049oj(int i6) {
        this.f13418k = i6;
        switch (i6) {
            case 3:
                this.f13419l = new C0660fo();
                this.f13420m = new C1464y2();
                return;
            case 29:
                return;
            default:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                this.f13419l = byteArrayOutputStream;
                this.f13420m = new DataOutputStream(byteArrayOutputStream);
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.Vs
    /* renamed from: b */
    public InterfaceC0447at mo2b() {
        AtomicInteger atomicInteger = C0258Be.f7314E;
        InterfaceC0447at mo2b = ((Vs) this.f13419l).mo2b();
        byte[] bArr = (byte[]) this.f13420m;
        return new C1527ze(new C0708gs(bArr), bArr.length, mo2b);
    }

    public C1049oj(C c6) {
        this.f13418k = 1;
        this.f13419l = c6;
        this.f13420m = new AtomicBoolean(false);
    }

    @Override // com.google.android.gms.internal.ads.R3
    public File b() {
        if (((File) this.f13419l) == null) {
            this.f13419l = new File(((Context) this.f13420m).getCacheDir(), "volley");
        }
        return (File) this.f13419l;
    }

    public C1049oj(C1513z7 c1513z7) {
        this.f13418k = 5;
        this.f13420m = c1513z7;
        this.f13419l = new HashMap();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.android.gms.internal.ads.Yj, com.google.android.gms.internal.ads.x5] */
    @Override // com.google.android.gms.internal.ads.InterfaceC1075p8
    /* renamed from: b */
    public JSONObject mo7b() {
        return ((AbstractBinderC1423x5) this.f13419l).n();
    }

    public C1049oj(C0875kl c0875kl) {
        this.f13418k = 18;
        this.f13420m = c0875kl;
        this.f13419l = new ConcurrentHashMap();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0881kr
    /* renamed from: b */
    public void mo3b() {
        B7 b7 = ((C0878ko) this.f13419l).f12840c;
        A7 a7 = (A7) this.f13420m;
        Parcel Q5 = b7.Q();
        AbstractC1467y5.e(Q5, a7);
        b7.s2(Q5, 1);
    }

    private final void m(Throwable th) {
    }

    private final void n(Throwable th) {
    }
}
