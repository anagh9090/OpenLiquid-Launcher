package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import k0.AbstractC1854a;

/* renamed from: com.google.android.gms.internal.ads.es, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0620es implements Vs, Ul, InterfaceC0733hG {

    /* renamed from: m, reason: collision with root package name */
    public static C0620es f12060m;

    /* renamed from: k, reason: collision with root package name */
    public Object f12061k;

    /* renamed from: l, reason: collision with root package name */
    public Object f12062l;

    public C0620es(int i6) {
        switch (i6) {
            case 3:
                this.f12061k = new HashMap();
                this.f12062l = new HashMap();
                return;
            default:
                Cl cl = new Cl(17);
                this.f12061k = cl;
                this.f12062l = new Yi(28, cl);
                return;
        }
    }

    public void a(Zx zx) {
        if (zx != null) {
            C0582dy c0582dy = new C0582dy(zx.f11274a, zx.f11275b);
            HashMap hashMap = (HashMap) this.f12061k;
            if (hashMap.containsKey(c0582dy)) {
                Zx zx2 = (Zx) hashMap.get(c0582dy);
                if (zx2.equals(zx) && zx.equals(zx2)) {
                    return;
                } else {
                    throw new GeneralSecurityException("Attempt to register non-equal PrimitiveConstructor object for already existing object of type: ".concat(c0582dy.toString()));
                }
            }
            hashMap.put(c0582dy, zx);
            return;
        }
        throw new NullPointerException("primitive constructor must be non-null");
    }

    @Override // com.google.android.gms.internal.ads.Vs
    /* renamed from: b */
    public InterfaceC0447at mo2b() {
        C0586e1 c0586e1 = (C0586e1) this.f12062l;
        return new Yu((Context) this.f12061k, new Kw(null, c0586e1.f11936k, c0586e1.f11937l, false, (C1064oy) c0586e1.f11938m));
    }

    public void c(Object obj, String str) {
        boolean commit;
        boolean z5 = obj instanceof String;
        SharedPreferences sharedPreferences = (SharedPreferences) this.f12062l;
        if (z5) {
            commit = sharedPreferences.edit().putString(str, (String) obj).commit();
        } else if (obj instanceof Long) {
            commit = sharedPreferences.edit().putLong(str, ((Long) obj).longValue()).commit();
        } else if (obj instanceof Boolean) {
            commit = sharedPreferences.edit().putBoolean(str, ((Boolean) obj).booleanValue()).commit();
        } else {
            String.valueOf(obj.getClass());
            StringBuilder p5 = AbstractC1854a.p("Failed to store ", str, " for app ");
            p5.append((String) this.f12061k);
            throw new IOException(p5.toString());
        }
        if (commit) {
            return;
        }
        StringBuilder p52 = AbstractC1854a.p("Failed to store ", str, " for app ");
        p52.append((String) this.f12061k);
        throw new IOException(p52.toString());
    }

    public boolean d(int i6) {
        return ((r) this.f12061k).f13914a.get(i6);
    }

    public void e(String str) {
        if (((SharedPreferences) this.f12062l).edit().remove(str).commit()) {
            return;
        }
        throw new IOException("Failed to remove " + str + " for app " + ((String) this.f12061k));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0733hG
    public Iu i(int i6, C1219se c1219se, int[] iArr) {
        int i7;
        int i8;
        boolean z5;
        int i9;
        int i10;
        boolean z6;
        boolean z7;
        int i11;
        int i12;
        Point point;
        C1219se c1219se2 = c1219se;
        int i13 = ((int[]) this.f12062l)[i6];
        C0601eG c0601eG = (C0601eG) this.f12061k;
        int i14 = c0601eG.f14108a;
        if (i14 != Integer.MAX_VALUE) {
            int i15 = c0601eG.f14109b;
            if (i15 == Integer.MAX_VALUE) {
                i7 = Integer.MAX_VALUE;
            } else {
                int i16 = Integer.MAX_VALUE;
                for (int i17 = 0; i17 < c1219se2.f14104a; i17++) {
                    A0 a02 = c1219se2.f14107d[i17];
                    int i18 = a02.f7135r;
                    if (i18 > 0 && (i10 = a02.f7136s) > 0) {
                        if (i18 <= i10) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        if (i14 <= i15) {
                            z7 = false;
                        } else {
                            z7 = true;
                        }
                        if (z6 != z7) {
                            i12 = i14;
                            i11 = i15;
                        } else {
                            i11 = i14;
                            i12 = i15;
                        }
                        if (i18 * i12 >= i10 * i11) {
                            int i19 = AbstractC1230sp.f14158a;
                            point = new Point(i11, ((r10 + i18) - 1) / i18);
                        } else {
                            int i20 = AbstractC1230sp.f14158a;
                            point = new Point(((r9 + i10) - 1) / i10, i12);
                        }
                        int i21 = a02.f7135r;
                        int i22 = i21 * i10;
                        if (i21 >= ((int) (point.x * 0.98f)) && i10 >= ((int) (point.y * 0.98f)) && i22 < i16) {
                            i16 = i22;
                        }
                    }
                }
                i7 = i16;
            }
        } else {
            i7 = Integer.MAX_VALUE;
        }
        Object[] objArr = new Object[4];
        int i23 = 0;
        int i24 = 0;
        while (i23 < c1219se2.f14104a) {
            A0 a03 = c1219se2.f14107d[i23];
            int i25 = a03.f7135r;
            if (i25 != -1 && (i9 = a03.f7136s) != -1) {
                i8 = i25 * i9;
            } else {
                i8 = -1;
            }
            if (i7 == Integer.MAX_VALUE || (i8 != -1 && i8 <= i7)) {
                z5 = true;
            } else {
                z5 = false;
            }
            C0819jG c0819jG = new C0819jG(i6, c1219se2, i23, c0601eG, iArr[i23], z5);
            int i26 = i24 + 1;
            int length = objArr.length;
            if (length < i26) {
                objArr = Arrays.copyOf(objArr, AbstractC0928lu.d(length, i26));
            }
            objArr[i24] = c0819jG;
            i23++;
            c1219se2 = c1219se;
            i24 = i26;
        }
        return AbstractC1191ru.l(i24, objArr);
    }

    @Override // com.google.android.gms.internal.ads.Ul
    /* renamed from: k */
    public void mo1k(Object obj) {
        ((ED) obj).c((DD) this.f12061k, (C1257tF) this.f12062l);
    }

    public /* synthetic */ C0620es(Object obj, Object obj2) {
        this.f12061k = obj;
        this.f12062l = obj2;
    }

    public C0620es(CopyOnWriteArrayList copyOnWriteArrayList, C1389wF c1389wF) {
        this.f12062l = copyOnWriteArrayList;
        this.f12061k = c1389wF;
    }

    public C0620es(Context context, int i6) {
        switch (i6) {
            case 2:
                C0586e1 c0586e1 = new C0586e1(5);
                this.f12061k = context.getApplicationContext();
                this.f12062l = c0586e1;
                return;
            default:
                this.f12061k = context.getPackageName();
                this.f12062l = context.getSharedPreferences("paid_storage_sp", 0);
                return;
        }
    }

    public /* synthetic */ C0620es(C0626ey c0626ey) {
        this.f12061k = new HashMap(c0626ey.f12075a);
        this.f12062l = new HashMap(c0626ey.f12076b);
    }
}
