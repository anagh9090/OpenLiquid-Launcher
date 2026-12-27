package Z4;

import com.google.android.gms.internal.ads.Up;
import java.io.IOException;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final d5.i f4415a = d5.i.c("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* renamed from: b, reason: collision with root package name */
    public static final String[] f4416b = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f4417c = new String[64];

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f4418d = new String[256];

    static {
        int i6 = 0;
        int i7 = 0;
        while (true) {
            String[] strArr = f4418d;
            if (i7 >= strArr.length) {
                break;
            }
            Object[] objArr = {Integer.toBinaryString(i7)};
            byte[] bArr = U4.b.f3586a;
            strArr[i7] = String.format(Locale.US, "%8s", objArr).replace(' ', '0');
            i7++;
        }
        String[] strArr2 = f4417c;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i8 = iArr[0];
        strArr2[i8 | 8] = Up.q(new StringBuilder(), strArr2[i8], "|PADDED");
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i9 = 0; i9 < 3; i9++) {
            int i10 = iArr2[i9];
            int i11 = iArr[0];
            String[] strArr3 = f4417c;
            int i12 = i11 | i10;
            strArr3[i12] = strArr3[i11] + '|' + strArr3[i10];
            StringBuilder sb = new StringBuilder();
            sb.append(strArr3[i11]);
            sb.append('|');
            strArr3[i12 | 8] = Up.q(sb, strArr3[i10], "|PADDED");
        }
        while (true) {
            String[] strArr4 = f4417c;
            if (i6 < strArr4.length) {
                if (strArr4[i6] == null) {
                    strArr4[i6] = f4418d[i6];
                }
                i6++;
            } else {
                return;
            }
        }
    }

    public static String a(boolean z5, int i6, int i7, byte b2, byte b6) {
        String format;
        String str;
        String str2;
        String str3;
        String[] strArr = f4416b;
        if (b2 < strArr.length) {
            format = strArr[b2];
        } else {
            Object[] objArr = {Byte.valueOf(b2)};
            byte[] bArr = U4.b.f3586a;
            format = String.format(Locale.US, "0x%02x", objArr);
        }
        if (b6 == 0) {
            str = "";
        } else {
            String[] strArr2 = f4418d;
            if (b2 != 2 && b2 != 3) {
                if (b2 != 4 && b2 != 6) {
                    if (b2 != 7 && b2 != 8) {
                        String[] strArr3 = f4417c;
                        if (b6 < strArr3.length) {
                            str2 = strArr3[b6];
                        } else {
                            str2 = strArr2[b6];
                        }
                        if (b2 == 5 && (b6 & 4) != 0) {
                            str = str2.replace("HEADERS", "PUSH_PROMISE");
                        } else if (b2 == 0 && (b6 & 32) != 0) {
                            str = str2.replace("PRIORITY", "COMPRESSED");
                        } else {
                            str = str2;
                        }
                    }
                } else if (b6 == 1) {
                    str = "ACK";
                } else {
                    str = strArr2[b6];
                }
            }
            str = strArr2[b6];
        }
        if (z5) {
            str3 = "<<";
        } else {
            str3 = ">>";
        }
        Object[] objArr2 = {str3, Integer.valueOf(i6), Integer.valueOf(i7), format, str};
        byte[] bArr2 = U4.b.f3586a;
        return String.format(Locale.US, "%s 0x%08x %5d %-13s %s", objArr2);
    }

    public static void b(String str, Object... objArr) {
        byte[] bArr = U4.b.f3586a;
        throw new IllegalArgumentException(String.format(Locale.US, str, objArr));
    }

    public static void c(String str, Object... objArr) {
        byte[] bArr = U4.b.f3586a;
        throw new IOException(String.format(Locale.US, str, objArr));
    }
}
