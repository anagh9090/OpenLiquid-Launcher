package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes.dex */
public abstract class Hy {

    /* renamed from: a, reason: collision with root package name */
    public static final C0337Nf f8677a;

    /* renamed from: b, reason: collision with root package name */
    public static final C0337Nf f8678b;

    /* renamed from: c, reason: collision with root package name */
    public static final Xx f8679c;

    /* renamed from: d, reason: collision with root package name */
    public static final Vx f8680d;
    public static final Fx e;

    /* renamed from: f, reason: collision with root package name */
    public static final Cx f8681f;

    static {
        C0857kA b2 = AbstractC1108py.b("type.googleapis.com/google.crypto.tink.HmacKey");
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        Uz uz = Uz.RAW;
        C1503yy c1503yy = C1503yy.e;
        hashMap.put(uz, c1503yy);
        hashMap2.put(c1503yy, uz);
        Uz uz2 = Uz.TINK;
        C1503yy c1503yy2 = C1503yy.f15679b;
        hashMap.put(uz2, c1503yy2);
        hashMap2.put(c1503yy2, uz2);
        Uz uz3 = Uz.LEGACY;
        C1503yy c1503yy3 = C1503yy.f15681d;
        hashMap.put(uz3, c1503yy3);
        hashMap2.put(c1503yy3, uz3);
        Uz uz4 = Uz.CRUNCHY;
        C1503yy c1503yy4 = C1503yy.f15680c;
        hashMap.put(uz4, c1503yy4);
        hashMap2.put(c1503yy4, uz4);
        f8677a = new C0337Nf(Collections.unmodifiableMap(hashMap), Collections.unmodifiableMap(hashMap2));
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        EnumC1196rz enumC1196rz = EnumC1196rz.SHA1;
        C1459xy c1459xy = C1459xy.f15470b;
        hashMap3.put(enumC1196rz, c1459xy);
        hashMap4.put(c1459xy, enumC1196rz);
        EnumC1196rz enumC1196rz2 = EnumC1196rz.SHA224;
        C1459xy c1459xy2 = C1459xy.f15471c;
        hashMap3.put(enumC1196rz2, c1459xy2);
        hashMap4.put(c1459xy2, enumC1196rz2);
        EnumC1196rz enumC1196rz3 = EnumC1196rz.SHA256;
        C1459xy c1459xy3 = C1459xy.f15472d;
        hashMap3.put(enumC1196rz3, c1459xy3);
        hashMap4.put(c1459xy3, enumC1196rz3);
        EnumC1196rz enumC1196rz4 = EnumC1196rz.SHA384;
        C1459xy c1459xy4 = C1459xy.e;
        hashMap3.put(enumC1196rz4, c1459xy4);
        hashMap4.put(c1459xy4, enumC1196rz4);
        EnumC1196rz enumC1196rz5 = EnumC1196rz.SHA512;
        C1459xy c1459xy5 = C1459xy.f15473f;
        hashMap3.put(enumC1196rz5, c1459xy5);
        hashMap4.put(c1459xy5, enumC1196rz5);
        f8678b = new C0337Nf(Collections.unmodifiableMap(hashMap3), Collections.unmodifiableMap(hashMap4));
        f8679c = new Xx(C1547zy.class, new C0931lx(27));
        f8680d = new Vx(b2, new C0931lx(28));
        e = new Fx(C1327uy.class, new C0931lx(29));
        f8681f = new Cx(b2, new Gy(0));
    }
}
