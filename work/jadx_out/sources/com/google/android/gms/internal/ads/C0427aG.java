package com.google.android.gms.internal.ads;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.LocaleList;
import android.text.TextUtils;

/* renamed from: com.google.android.gms.internal.ads.aG, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0427aG extends AbstractC0777iG implements Comparable {

    /* renamed from: A, reason: collision with root package name */
    public final int f11308A;

    /* renamed from: B, reason: collision with root package name */
    public final int f11309B;

    /* renamed from: C, reason: collision with root package name */
    public final int f11310C;

    /* renamed from: D, reason: collision with root package name */
    public final int f11311D;

    /* renamed from: E, reason: collision with root package name */
    public final boolean f11312E;

    /* renamed from: F, reason: collision with root package name */
    public final boolean f11313F;

    /* renamed from: o, reason: collision with root package name */
    public final int f11314o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f11315p;

    /* renamed from: q, reason: collision with root package name */
    public final String f11316q;

    /* renamed from: r, reason: collision with root package name */
    public final C0601eG f11317r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f11318s;

    /* renamed from: t, reason: collision with root package name */
    public final int f11319t;

    /* renamed from: u, reason: collision with root package name */
    public final int f11320u;

    /* renamed from: v, reason: collision with root package name */
    public final int f11321v;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f11322w;

    /* renamed from: x, reason: collision with root package name */
    public final int f11323x;

    /* renamed from: y, reason: collision with root package name */
    public final int f11324y;

    /* renamed from: z, reason: collision with root package name */
    public final boolean f11325z;

    public C0427aG(int i6, C1219se c1219se, int i7, C0601eG c0601eG, int i8, boolean z5, YF yf) {
        super(i6, c1219se, i7);
        int i9;
        int i10;
        int i11;
        int bitCount;
        boolean z6;
        boolean z7;
        String[] strArr;
        int i12;
        boolean z8;
        boolean z9;
        boolean z10;
        LocaleList locales;
        String languageTags;
        this.f11317r = c0601eG;
        int i13 = 1;
        if (true != c0601eG.f12009n) {
            i9 = 16;
        } else {
            i9 = 24;
        }
        this.f11316q = C0863kG.c(this.f12505n.f7123d);
        this.f11318s = Ct.t(i8, false);
        int i14 = 0;
        while (true) {
            Iu iu = c0601eG.f14111d;
            i10 = Integer.MAX_VALUE;
            if (i14 < iu.f8797n) {
                i11 = C0863kG.b(this.f12505n, (String) iu.get(i14), false);
                if (i11 > 0) {
                    break;
                } else {
                    i14++;
                }
            } else {
                i14 = Integer.MAX_VALUE;
                i11 = 0;
                break;
            }
        }
        this.f11320u = i14;
        this.f11319t = i11;
        int i15 = this.f12505n.f7124f;
        if (i15 != 0 && i15 == 0) {
            bitCount = Integer.MAX_VALUE;
        } else {
            bitCount = Integer.bitCount(0);
        }
        this.f11321v = bitCount;
        A0 a02 = this.f12505n;
        int i16 = a02.f7124f;
        if (i16 == 0 || (i16 & 1) != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.f11322w = z6;
        if (1 != (a02.e & 1)) {
            z7 = false;
        } else {
            z7 = true;
        }
        this.f11325z = z7;
        this.f11308A = a02.f7143z;
        this.f11309B = a02.f7112A;
        this.f11310C = a02.f7126i;
        this.f11315p = yf.k(a02);
        Configuration configuration = Resources.getSystem().getConfiguration();
        if (AbstractC1230sp.f14158a >= 24) {
            locales = configuration.getLocales();
            languageTags = locales.toLanguageTags();
            strArr = languageTags.split(",", -1);
        } else {
            strArr = new String[]{configuration.locale.toLanguageTag()};
        }
        for (int i17 = 0; i17 < strArr.length; i17++) {
            strArr[i17] = AbstractC1230sp.a(strArr[i17]);
        }
        int i18 = 0;
        while (true) {
            if (i18 < strArr.length) {
                i12 = C0863kG.b(this.f12505n, strArr[i18], false);
                if (i12 > 0) {
                    break;
                } else {
                    i18++;
                }
            } else {
                i18 = Integer.MAX_VALUE;
                i12 = 0;
                break;
            }
        }
        this.f11323x = i18;
        this.f11324y = i12;
        int i19 = 0;
        while (true) {
            Iu iu2 = c0601eG.e;
            if (i19 >= iu2.f8797n) {
                break;
            }
            String str = this.f12505n.f7130m;
            if (str != null && str.equals(iu2.get(i19))) {
                i10 = i19;
                break;
            }
            i19++;
        }
        this.f11311D = i10;
        if ((i8 & 384) == 128) {
            z8 = true;
        } else {
            z8 = false;
        }
        this.f11312E = z8;
        if ((i8 & 64) == 64) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.f11313F = z9;
        C0601eG c0601eG2 = this.f11317r;
        if (!Ct.t(i8, c0601eG2.f12011p) || (!(z10 = this.f11315p) && !c0601eG2.f12008m)) {
            i13 = 0;
        } else if (Ct.t(i8, false) && z10 && this.f12505n.f7126i != -1 && ((c0601eG2.f12012q || !z5) && (i9 & i8) != 0)) {
            i13 = 2;
        }
        this.f11314o = i13;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0777iG
    public final int a() {
        return this.f11314o;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0777iG
    public final /* bridge */ /* synthetic */ boolean b(AbstractC0777iG abstractC0777iG) {
        String str;
        int i6;
        C0427aG c0427aG = (C0427aG) abstractC0777iG;
        this.f11317r.getClass();
        A0 a02 = this.f12505n;
        int i7 = a02.f7143z;
        if (i7 != -1) {
            A0 a03 = c0427aG.f12505n;
            if (i7 == a03.f7143z && (str = a02.f7130m) != null && TextUtils.equals(str, a03.f7130m) && (i6 = a02.f7112A) != -1 && i6 == a03.f7112A && this.f11312E == c0427aG.f11312E && this.f11313F == c0427aG.f11313F) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C0427aG c0427aG) {
        C0754hu c0754hu = C0863kG.f12781j;
        boolean z5 = this.f11318s;
        boolean z6 = this.f11315p;
        C0754hu c0754hu2 = c0754hu;
        if (!z6 || !z5) {
            c0754hu2 = new Object();
        }
        AbstractC0884ku d6 = AbstractC0884ku.f12852a.d(z5, c0427aG.f11318s);
        Integer valueOf = Integer.valueOf(this.f11320u);
        Integer valueOf2 = Integer.valueOf(c0427aG.f11320u);
        Gu gu = Gu.f8476m;
        AbstractC0884ku c6 = d6.c(valueOf, valueOf2, gu).b(this.f11319t, c0427aG.f11319t).b(this.f11321v, c0427aG.f11321v).d(this.f11325z, c0427aG.f11325z).d(this.f11322w, c0427aG.f11322w).c(Integer.valueOf(this.f11323x), Integer.valueOf(c0427aG.f11323x), gu).b(this.f11324y, c0427aG.f11324y).d(z6, c0427aG.f11315p).c(Integer.valueOf(this.f11311D), Integer.valueOf(c0427aG.f11311D), gu);
        this.f11317r.getClass();
        AbstractC0884ku c7 = c6.d(this.f11312E, c0427aG.f11312E).d(this.f11313F, c0427aG.f11313F).c(Integer.valueOf(this.f11308A), Integer.valueOf(c0427aG.f11308A), c0754hu2).c(Integer.valueOf(this.f11309B), Integer.valueOf(c0427aG.f11309B), c0754hu2);
        AbstractC0884ku abstractC0884ku = c7;
        if (AbstractC1230sp.c(this.f11316q, c0427aG.f11316q)) {
            abstractC0884ku = c7.c(Integer.valueOf(this.f11310C), Integer.valueOf(c0427aG.f11310C), c0754hu2);
        }
        return abstractC0884ku.a();
    }
}
