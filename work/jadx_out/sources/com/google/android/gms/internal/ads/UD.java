package com.google.android.gms.internal.ads;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: classes.dex */
public final class UD {

    /* renamed from: c, reason: collision with root package name */
    public static final UD f10401c = new UD(AbstractC1191ru.o(TD.f10294d));

    /* renamed from: d, reason: collision with root package name */
    public static final Iu f10402d;
    public static final Nu e;

    /* renamed from: a, reason: collision with root package name */
    public final SparseArray f10403a = new SparseArray();

    /* renamed from: b, reason: collision with root package name */
    public final int f10404b;

    static {
        Object[] objArr = {2, 5, 6};
        Ct.A(3, objArr);
        f10402d = AbstractC1191ru.l(3, objArr);
        O3 o32 = new O3(4);
        o32.c(5, 6);
        o32.c(17, 6);
        o32.c(7, 6);
        o32.c(30, 10);
        o32.c(18, 6);
        o32.c(6, 8);
        o32.c(8, 8);
        o32.c(14, 8);
        e = o32.n();
    }

    public UD(Iu iu) {
        for (int i6 = 0; i6 < iu.f8797n; i6++) {
            TD td = (TD) iu.get(i6);
            this.f10403a.put(td.f10295a, td);
        }
        int i7 = 0;
        for (int i8 = 0; i8 < this.f10403a.size(); i8++) {
            i7 = Math.max(i7, ((TD) this.f10403a.valueAt(i8)).f10296b);
        }
        this.f10404b = i7;
    }

    public static UD b(Context context, C0946mB c0946mB, YD yd) {
        return c(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), c0946mB, yd);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a6, code lost:
    
        if ("Xiaomi".equals(r3) == false) goto L44;
     */
    /* JADX WARN: Type inference failed for: r8v2, types: [com.google.android.gms.internal.ads.tu, com.google.android.gms.internal.ads.lu] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static UD c(Context context, Intent intent, C0946mB c0946mB, YD yd) {
        boolean z5;
        Object systemService = context.getSystemService("audio");
        systemService.getClass();
        AudioManager audioManager = (AudioManager) systemService;
        if (yd == null) {
            if (AbstractC1230sp.f14158a >= 33) {
                yd = SD.b(audioManager, c0946mB);
            } else {
                yd = null;
            }
        }
        int i6 = AbstractC1230sp.f14158a;
        if (i6 >= 33 && (AbstractC1230sp.f(context) || (i6 >= 23 && context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")))) {
            return SD.a(audioManager, c0946mB);
        }
        if (i6 >= 23 && QD.a(audioManager, yd)) {
            return f10401c;
        }
        ?? abstractC0928lu = new AbstractC0928lu(4);
        abstractC0928lu.f(2);
        if (i6 >= 29 && (AbstractC1230sp.f(context) || (i6 >= 23 && context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")))) {
            abstractC0928lu.g(RD.b(c0946mB));
            return new UD(d(At.R(abstractC0928lu.h()), 10));
        }
        ContentResolver contentResolver = context.getContentResolver();
        if (Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z5) {
            String str = AbstractC1230sp.f14160c;
            if (!"Amazon".equals(str)) {
            }
        }
        if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            abstractC0928lu.g(f10402d);
        }
        if (intent != null && !z5 && intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) == 1) {
            int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
            if (intArrayExtra != null) {
                abstractC0928lu.g(At.O(intArrayExtra));
            }
            return new UD(d(At.R(abstractC0928lu.h()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)));
        }
        return new UD(d(At.R(abstractC0928lu.h()), 10));
    }

    public static Iu d(int[] iArr, int i6) {
        Object[] objArr = new Object[4];
        int i7 = 0;
        int i8 = 0;
        while (i7 < iArr.length) {
            TD td = new TD(iArr[i7], i6);
            int i9 = i8 + 1;
            int length = objArr.length;
            if (length < i9) {
                objArr = Arrays.copyOf(objArr, AbstractC0928lu.d(length, i9));
            }
            objArr[i8] = td;
            i7++;
            i8 = i9;
        }
        return AbstractC1191ru.l(i8, objArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x0043, code lost:
    
        if (r1.indexOfKey(30) < 0) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f7 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair a(A0 a02, C0946mB c0946mB) {
        int o5;
        String str = a02.f7130m;
        str.getClass();
        int a6 = AbstractC0734ha.a(str, a02.f7127j);
        Integer valueOf = Integer.valueOf(a6);
        Nu nu = e;
        if (nu.containsKey(valueOf)) {
            SparseArray sparseArray = this.f10403a;
            int i6 = 8;
            if (a6 == 18) {
                if (sparseArray.indexOfKey(18) >= 0) {
                    a6 = 18;
                } else {
                    a6 = 6;
                    if (sparseArray.indexOfKey(a6) >= 0) {
                        TD td = (TD) sparseArray.get(a6);
                        td.getClass();
                        boolean z5 = false;
                        int i7 = td.f10296b;
                        AbstractC1323uu abstractC1323uu = td.f10297c;
                        int i8 = a02.f7143z;
                        if (i8 != -1 && a6 != 18) {
                            if (a02.f7130m.equals("audio/vnd.dts.uhd;profile=p2") && AbstractC1230sp.f14158a < 33) {
                                if (i8 > 10) {
                                    return null;
                                }
                            } else {
                                if (abstractC1323uu == null) {
                                    if (i8 <= i7) {
                                        z5 = true;
                                    }
                                } else {
                                    int o6 = AbstractC1230sp.o(i8);
                                    if (o6 != 0) {
                                        z5 = abstractC1323uu.contains(Integer.valueOf(o6));
                                    }
                                }
                                if (!z5) {
                                    return null;
                                }
                            }
                        } else {
                            int i9 = a02.f7112A;
                            if (i9 == -1) {
                                i9 = 48000;
                            }
                            if (abstractC1323uu == null) {
                                int i10 = AbstractC1230sp.f14158a;
                                int i11 = td.f10295a;
                                if (i10 >= 29) {
                                    i7 = RD.a(i11, i9, c0946mB);
                                } else {
                                    Object obj = 0;
                                    Object obj2 = nu.get(Integer.valueOf(i11));
                                    if (obj2 != null) {
                                        obj = obj2;
                                    }
                                    i7 = ((Integer) obj).intValue();
                                }
                            }
                            i8 = i7;
                        }
                        int i12 = AbstractC1230sp.f14158a;
                        if (i12 <= 28) {
                            if (i8 != 7) {
                                if (i8 == 3 || i8 == 4 || i8 == 5) {
                                    i6 = 6;
                                }
                            }
                            if (i12 <= 26 && "fugu".equals(AbstractC1230sp.f14159b) && i6 == 1) {
                                i6 = 2;
                            }
                            o5 = AbstractC1230sp.o(i6);
                            if (o5 == 0) {
                                return Pair.create(Integer.valueOf(a6), Integer.valueOf(o5));
                            }
                            return null;
                        }
                        i6 = i8;
                        if (i12 <= 26) {
                            i6 = 2;
                        }
                        o5 = AbstractC1230sp.o(i6);
                        if (o5 == 0) {
                        }
                    } else {
                        return null;
                    }
                }
            }
            if (a6 == 8) {
                if (sparseArray.indexOfKey(8) >= 0) {
                    a6 = 8;
                }
                a6 = 7;
                if (sparseArray.indexOfKey(a6) >= 0) {
                }
            }
            if (a6 == 30) {
            }
            if (sparseArray.indexOfKey(a6) >= 0) {
            }
        } else {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0019, code lost:
    
        if (r0 != false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        boolean contentEquals;
        if (this != obj) {
            if (obj instanceof UD) {
                UD ud = (UD) obj;
                SparseArray sparseArray = this.f10403a;
                SparseArray sparseArray2 = ud.f10403a;
                if (AbstractC1230sp.f14158a >= 31) {
                    contentEquals = sparseArray.contentEquals(sparseArray2);
                } else {
                    int size = sparseArray.size();
                    if (size == sparseArray2.size()) {
                        for (int i6 = 0; i6 < size; i6++) {
                            if (!Objects.equals(sparseArray.valueAt(i6), sparseArray2.get(sparseArray.keyAt(i6)))) {
                                break;
                            }
                        }
                        if (this.f10404b == ud.f10404b) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i6;
        int i7 = AbstractC1230sp.f14158a;
        SparseArray sparseArray = this.f10403a;
        if (i7 >= 31) {
            i6 = sparseArray.contentHashCode();
        } else {
            int i8 = 17;
            for (int i9 = 0; i9 < sparseArray.size(); i9++) {
                i8 = Objects.hashCode(sparseArray.valueAt(i9)) + ((sparseArray.keyAt(i9) + (i8 * 31)) * 31);
            }
            i6 = i8;
        }
        return (i6 * 31) + this.f10404b;
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f10404b + ", audioProfiles=" + this.f10403a.toString() + "]";
    }
}
