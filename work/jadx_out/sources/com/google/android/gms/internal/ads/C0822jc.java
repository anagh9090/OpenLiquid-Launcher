package com.google.android.gms.internal.ads;

import B1.C0031n;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import java.util.ArrayList;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.jc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0822jc implements InterfaceC1542zt {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12674a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12675b;

    public /* synthetic */ C0822jc(int i6, Object obj) {
        this.f12674a = i6;
        this.f12675b = obj;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.android.gms.internal.ads.InterfaceC1542zt
    public final Object a(Object obj) {
        SharedPreferences sharedPreferences;
        String str;
        boolean z5;
        String str2;
        float f6;
        int i6;
        int i7;
        int i8;
        DisplayMetrics displayMetrics;
        int i9 = 0;
        int i10 = -1;
        String str3 = null;
        Object obj2 = this.f12675b;
        switch (this.f12674a) {
            case 0:
                JSONObject jSONObject = (JSONObject) obj;
                C0031n c0031n = (C0031n) obj2;
                c0031n.getClass();
                C1161r7 c1161r7 = AbstractC1293u7.f14557a;
                B1.r rVar = B1.r.f441d;
                C1110q c1110q = rVar.f443b;
                int i11 = 0;
                try {
                    sharedPreferences = ((Context) c0031n.f430m).getSharedPreferences("google_ads_flags", 0);
                } catch (IllegalStateException unused) {
                    E1.k.j(5);
                    sharedPreferences = null;
                }
                if (sharedPreferences != null) {
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    ArrayList arrayList = (ArrayList) rVar.f442a.f9900l;
                    int size = arrayList.size();
                    while (i11 < size) {
                        Object obj3 = arrayList.get(i11);
                        i11++;
                        C1161r7 c1161r72 = (C1161r7) obj3;
                        if (c1161r72.f13930a == 1) {
                            Object a6 = c1161r72.a(jSONObject);
                            switch (c1161r72.e) {
                                case 0:
                                    edit.putBoolean(c1161r72.f13931b, ((Boolean) a6).booleanValue());
                                    break;
                                case 1:
                                    edit.putInt(c1161r72.f13931b, ((Integer) a6).intValue());
                                    break;
                                case 2:
                                    edit.putLong(c1161r72.f13931b, ((Long) a6).longValue());
                                    break;
                                case 3:
                                    edit.putFloat(c1161r72.f13931b, ((Float) a6).floatValue());
                                    break;
                                default:
                                    edit.putString(c1161r72.f13931b, (String) a6);
                                    break;
                            }
                        }
                    }
                    if (jSONObject != null) {
                        edit.putString("flag_configuration", jSONObject.toString());
                    } else {
                        E1.k.e("Flag Json is null.");
                    }
                    C1110q c1110q2 = B1.r.f441d.f443b;
                    edit.commit();
                    SharedPreferences sharedPreferences2 = (SharedPreferences) c0031n.f431n;
                    if (sharedPreferences2 != null) {
                        SharedPreferences.Editor edit2 = sharedPreferences2.edit();
                        A1.r.f67A.f75j.getClass();
                        edit2.putLong("js_last_update", System.currentTimeMillis()).apply();
                    }
                }
                return null;
            case 1:
                InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) obj;
                Dk dk = (Dk) obj2;
                interfaceC0306Ie.K0("/result", dk.f7803h);
                C0390We J2 = interfaceC0306Ie.J();
                A1.a aVar = new A1.a(dk.f7800c, null);
                C1489yk c1489yk = dk.f7798a;
                J2.r(null, c1489yk, c1489yk, c1489yk, c1489yk, false, null, aVar, null, null, dk.f7804i, dk.f7805j, dk.f7801d, null, null, null, null, null, null);
                return interfaceC0306Ie;
            case 2:
                Cm cm = (Cm) obj2;
                Cl.f(cm.f7548c, (JSONObject) obj);
                return cm;
            case 3:
                return ((C1484yf) obj2).f0();
            case 4:
                Uo uo = (Uo) obj2;
                Iq iq = (Iq) uo.f10470c;
                B1.Y0 y02 = iq.e;
                B1.Y0[] y0Arr = y02.f369q;
                if (y0Arr == null) {
                    String str4 = y02.f363k;
                    z5 = y02.f371s;
                    str = str4;
                } else {
                    str = null;
                    z5 = false;
                    boolean z6 = false;
                    boolean z7 = false;
                    for (B1.Y0 y03 : y0Arr) {
                        boolean z8 = y03.f371s;
                        if (!z8 && !z6) {
                            str = y03.f363k;
                            z6 = true;
                        }
                        if (z8) {
                            if (!z7) {
                                z5 = true;
                            }
                            z7 = true;
                        }
                        if (!z6 || !z7) {
                        }
                    }
                }
                Resources resources = ((Context) uo.f10471d).getResources();
                if (resources != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
                    float f7 = displayMetrics.density;
                    int i12 = displayMetrics.widthPixels;
                    int i13 = displayMetrics.heightPixels;
                    str2 = ((C1394wd) uo.e).d().B();
                    i7 = i13;
                    i6 = i12;
                    f6 = f7;
                } else {
                    str2 = null;
                    f6 = 0.0f;
                    i6 = 0;
                    i7 = 0;
                }
                StringBuilder sb = new StringBuilder();
                B1.Y0[] y0Arr2 = y02.f369q;
                if (y0Arr2 != null) {
                    boolean z9 = false;
                    for (B1.Y0 y04 : y0Arr2) {
                        if (y04.f371s) {
                            z9 = true;
                        } else {
                            if (sb.length() != 0) {
                                sb.append("|");
                            }
                            int i14 = y04.f367o;
                            if (i14 == -1) {
                                if (f6 != 0.0f) {
                                    i14 = (int) (y04.f368p / f6);
                                } else {
                                    i14 = -1;
                                }
                            }
                            sb.append(i14);
                            sb.append("x");
                            int i15 = -2;
                            int i16 = y04.f364l;
                            if (i16 == -2) {
                                if (f6 != 0.0f) {
                                    i15 = (int) (y04.f365m / f6);
                                }
                            } else {
                                i15 = i16;
                            }
                            sb.append(i15);
                        }
                    }
                    if (z9) {
                        if (sb.length() != 0) {
                            i8 = 0;
                            sb.insert(0, "|");
                        } else {
                            i8 = 0;
                        }
                        sb.insert(i8, "320x50");
                    }
                }
                return new Vo(y02, str, z5, sb.toString(), f6, i6, i7, str2, iq.f8788q);
            case 5:
                ((C1394wd) ((Lo) obj2).f9242d).i("AppSetIdInfoSignal", (Exception) obj);
                return new C0573dp(str3, i10, i9);
            case 6:
                ((C1394wd) ((To) obj2).f10339b).i("AppSetIdInfoGmscoreSignal", (Exception) obj);
                return new C0573dp(str3, i10, 2);
            case 7:
                ((C1394wd) ((To) obj2).f10339b).i("AttestationTokenSignal", (Exception) obj);
                return null;
            case 8:
                ((C1394wd) ((Op) obj2).e).i("TrustlessTokenSignal", (Exception) obj);
                return null;
            default:
                C0445ar c0445ar = (C0445ar) obj2;
                c0445ar.f11364c = (Sg) obj;
                return c0445ar;
        }
    }
}
