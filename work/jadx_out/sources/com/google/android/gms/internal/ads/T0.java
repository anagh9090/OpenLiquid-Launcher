package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class T0 extends O0 {
    public static final Parcelable.Creator<T0> CREATOR = new C0(13);

    /* renamed from: l, reason: collision with root package name */
    public final String f10262l;

    /* renamed from: m, reason: collision with root package name */
    public final AbstractC1191ru f10263m;

    public T0(String str, String str2, Iu iu) {
        super(str);
        K.M(!iu.isEmpty());
        this.f10262l = str2;
        AbstractC1191ru m5 = AbstractC1191ru.m(iu);
        this.f10263m = m5;
    }

    public static ArrayList b(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
                return arrayList;
            }
            if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                return arrayList;
            }
            if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.internal.ads.O0, com.google.android.gms.internal.ads.InterfaceC1032o9
    public final void a(C1338v8 c1338v8) {
        char c6;
        int i6;
        byte b2;
        Long valueOf;
        byte b6;
        String str = this.f9531k;
        switch (str.hashCode()) {
            case 82815:
                if (str.equals("TAL")) {
                    c6 = 6;
                    break;
                }
                c6 = 65535;
                break;
            case 82878:
                if (str.equals("TCM")) {
                    c6 = 16;
                    break;
                }
                c6 = 65535;
                break;
            case 82897:
                if (str.equals("TDA")) {
                    c6 = '\f';
                    break;
                }
                c6 = 65535;
                break;
            case 83253:
                if (str.equals("TP1")) {
                    c6 = 2;
                    break;
                }
                c6 = 65535;
                break;
            case 83254:
                if (str.equals("TP2")) {
                    c6 = 4;
                    break;
                }
                c6 = 65535;
                break;
            case 83255:
                if (str.equals("TP3")) {
                    c6 = 18;
                    break;
                }
                c6 = 65535;
                break;
            case 83341:
                if (str.equals("TRK")) {
                    c6 = '\b';
                    break;
                }
                c6 = 65535;
                break;
            case 83378:
                if (str.equals("TT2")) {
                    c6 = 0;
                    break;
                }
                c6 = 65535;
                break;
            case 83536:
                if (str.equals("TXT")) {
                    c6 = 20;
                    break;
                }
                c6 = 65535;
                break;
            case 83552:
                if (str.equals("TYE")) {
                    c6 = '\n';
                    break;
                }
                c6 = 65535;
                break;
            case 2567331:
                if (str.equals("TALB")) {
                    c6 = 7;
                    break;
                }
                c6 = 65535;
                break;
            case 2569357:
                if (str.equals("TCOM")) {
                    c6 = 17;
                    break;
                }
                c6 = 65535;
                break;
            case 2569358:
                if (str.equals("TCON")) {
                    c6 = 22;
                    break;
                }
                c6 = 65535;
                break;
            case 2569891:
                if (str.equals("TDAT")) {
                    c6 = '\r';
                    break;
                }
                c6 = 65535;
                break;
            case 2570401:
                if (str.equals("TDRC")) {
                    c6 = 14;
                    break;
                }
                c6 = 65535;
                break;
            case 2570410:
                if (str.equals("TDRL")) {
                    c6 = 15;
                    break;
                }
                c6 = 65535;
                break;
            case 2571565:
                if (str.equals("TEXT")) {
                    c6 = 21;
                    break;
                }
                c6 = 65535;
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    c6 = 1;
                    break;
                }
                c6 = 65535;
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    c6 = 3;
                    break;
                }
                c6 = 65535;
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    c6 = 5;
                    break;
                }
                c6 = 65535;
                break;
            case 2581514:
                if (str.equals("TPE3")) {
                    c6 = 19;
                    break;
                }
                c6 = 65535;
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    c6 = '\t';
                    break;
                }
                c6 = 65535;
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    c6 = 11;
                    break;
                }
                c6 = 65535;
                break;
            default:
                c6 = 65535;
                break;
        }
        Integer num = null;
        AbstractC1191ru abstractC1191ru = this.f10263m;
        try {
            switch (c6) {
                case 0:
                case 1:
                    c1338v8.f14944a = (CharSequence) abstractC1191ru.get(0);
                    return;
                case 2:
                case 3:
                    c1338v8.f14945b = (CharSequence) abstractC1191ru.get(0);
                    return;
                case 4:
                case 5:
                    c1338v8.f14947d = (CharSequence) abstractC1191ru.get(0);
                    return;
                case 6:
                case 7:
                    c1338v8.f14946c = (CharSequence) abstractC1191ru.get(0);
                    return;
                case '\b':
                case '\t':
                    String str2 = (String) abstractC1191ru.get(0);
                    int i7 = AbstractC1230sp.f14158a;
                    String[] split = str2.split("/", -1);
                    int parseInt = Integer.parseInt(split[0]);
                    if (split.length > 1) {
                        num = Integer.valueOf(Integer.parseInt(split[1]));
                    }
                    c1338v8.f14949h = Integer.valueOf(parseInt);
                    c1338v8.f14950i = num;
                    return;
                case '\n':
                case 11:
                    c1338v8.f14953l = Integer.valueOf(Integer.parseInt((String) abstractC1191ru.get(0)));
                    return;
                case '\f':
                case '\r':
                    String str3 = (String) abstractC1191ru.get(0);
                    int parseInt2 = Integer.parseInt(str3.substring(2, 4));
                    int parseInt3 = Integer.parseInt(str3.substring(0, 2));
                    c1338v8.f14954m = Integer.valueOf(parseInt2);
                    c1338v8.f14955n = Integer.valueOf(parseInt3);
                    return;
                case 14:
                    ArrayList b7 = b((String) abstractC1191ru.get(0));
                    int size = b7.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                c1338v8.f14955n = (Integer) b7.get(2);
                            } else {
                                return;
                            }
                        }
                        c1338v8.f14954m = (Integer) b7.get(1);
                    }
                    c1338v8.f14953l = (Integer) b7.get(0);
                    return;
                case 15:
                    ArrayList b8 = b((String) abstractC1191ru.get(0));
                    int size2 = b8.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                c1338v8.f14958q = (Integer) b8.get(2);
                            } else {
                                return;
                            }
                        }
                        c1338v8.f14957p = (Integer) b8.get(1);
                    }
                    c1338v8.f14956o = (Integer) b8.get(0);
                    return;
                case 16:
                case 17:
                    c1338v8.f14960s = (CharSequence) abstractC1191ru.get(0);
                    return;
                case 18:
                case 19:
                    c1338v8.f14961t = (CharSequence) abstractC1191ru.get(0);
                    return;
                case 20:
                case C0898l7.zzm /* 21 */:
                    c1338v8.f14959r = (CharSequence) abstractC1191ru.get(0);
                    return;
                case 22:
                    String str4 = (String) abstractC1191ru.get(0);
                    str4.getClass();
                    if (!str4.isEmpty()) {
                        char charAt = str4.charAt(0);
                        if (charAt == '-') {
                            i6 = 1;
                        } else {
                            i6 = 0;
                        }
                        if (i6 != str4.length()) {
                            int i8 = i6 + 1;
                            char charAt2 = str4.charAt(i6);
                            char c7 = 128;
                            if (charAt2 < 128) {
                                b2 = AbstractC0711gv.f12310a[charAt2];
                            } else {
                                byte[] bArr = AbstractC0711gv.f12310a;
                                b2 = -1;
                            }
                            if (b2 >= 0 && b2 < 10) {
                                long j6 = -b2;
                                while (true) {
                                    if (i8 < str4.length()) {
                                        int i9 = i8 + 1;
                                        char charAt3 = str4.charAt(i8);
                                        if (charAt3 < c7) {
                                            b6 = AbstractC0711gv.f12310a[charAt3];
                                        } else {
                                            byte[] bArr2 = AbstractC0711gv.f12310a;
                                            b6 = -1;
                                        }
                                        if (b6 >= 0 && b6 < 10 && j6 >= -922337203685477580L) {
                                            long j7 = j6 * 10;
                                            long j8 = b6;
                                            if (j7 >= j8 - Long.MIN_VALUE) {
                                                i8 = i9;
                                                j6 = j7 - j8;
                                                c7 = 128;
                                            }
                                        }
                                    } else if (charAt == '-') {
                                        valueOf = Long.valueOf(j6);
                                    } else if (j6 != Long.MIN_VALUE) {
                                        valueOf = Long.valueOf(-j6);
                                    }
                                }
                            }
                        }
                    }
                    valueOf = null;
                    if (valueOf != null && valueOf.longValue() == valueOf.intValue()) {
                        num = Integer.valueOf(valueOf.intValue());
                    }
                    if (num == null) {
                        c1338v8.f14962u = (CharSequence) abstractC1191ru.get(0);
                        return;
                    }
                    String a6 = P0.a(num.intValue());
                    if (a6 != null) {
                        c1338v8.f14962u = a6;
                        return;
                    }
                    return;
                default:
                    return;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && T0.class == obj.getClass()) {
            T0 t02 = (T0) obj;
            if (AbstractC1230sp.c(this.f9531k, t02.f9531k) && AbstractC1230sp.c(this.f10262l, t02.f10262l) && this.f10263m.equals(t02.f10263m)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int hashCode = this.f9531k.hashCode() + 527;
        String str = this.f10262l;
        if (str != null) {
            i6 = str.hashCode();
        } else {
            i6 = 0;
        }
        return this.f10263m.hashCode() + (((hashCode * 31) + i6) * 31);
    }

    @Override // com.google.android.gms.internal.ads.O0
    public final String toString() {
        return this.f9531k + ": description=" + this.f10262l + ": values=" + String.valueOf(this.f10263m);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f9531k);
        parcel.writeString(this.f10262l);
        parcel.writeStringArray((String[]) this.f10263m.toArray(new String[0]));
    }
}
