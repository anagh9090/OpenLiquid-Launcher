package com.google.android.gms.internal.ads;

import B1.C0035p;
import android.app.UiModeManager;
import android.content.Context;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.RandomAccessFile;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.security.DigestException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import k0.AbstractC1854a;
import org.json.JSONArray;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParser;
import u1.C2149e;

/* loaded from: classes.dex */
public abstract class L {

    /* renamed from: b, reason: collision with root package name */
    public static UiModeManager f9129b;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9130a = 8;

    public static C1421x3 A(G3 g32) {
        long j6;
        long j7;
        long j8;
        long j9;
        boolean z5;
        long j10;
        long j11;
        long j12;
        long j13;
        long j14;
        long currentTimeMillis = System.currentTimeMillis();
        Map map = g32.f8265c;
        if (map != null) {
            String str = (String) map.get("Date");
            if (str != null) {
                j6 = e(str);
            } else {
                j6 = 0;
            }
            String str2 = (String) map.get("Cache-Control");
            int i6 = 0;
            if (str2 != null) {
                String[] split = str2.split(",", 0);
                z5 = false;
                j8 = 0;
                j9 = 0;
                while (i6 < split.length) {
                    String trim = split[i6].trim();
                    if (!trim.equals("no-cache") && !trim.equals("no-store")) {
                        if (trim.startsWith("max-age=")) {
                            try {
                                j9 = Long.parseLong(trim.substring(8));
                            } catch (Exception unused) {
                            }
                        } else if (trim.startsWith("stale-while-revalidate=")) {
                            j8 = Long.parseLong(trim.substring(23));
                        } else if (trim.equals("must-revalidate") || trim.equals("proxy-revalidate")) {
                            z5 = true;
                        }
                        i6++;
                    } else {
                        return null;
                    }
                }
                j7 = 0;
                i6 = 1;
            } else {
                j7 = 0;
                j8 = 0;
                j9 = 0;
                z5 = false;
            }
            String str3 = (String) map.get("Expires");
            if (str3 != null) {
                j10 = e(str3);
            } else {
                j10 = j7;
            }
            String str4 = (String) map.get("Last-Modified");
            if (str4 != null) {
                j11 = currentTimeMillis;
                j12 = e(str4);
            } else {
                j11 = currentTimeMillis;
                j12 = j7;
            }
            String str5 = (String) map.get("ETag");
            if (i6 != 0) {
                long j15 = (j9 * 1000) + j11;
                if (z5) {
                    j14 = j15;
                } else {
                    Long.signum(j8);
                    j14 = (j8 * 1000) + j15;
                }
                j13 = j15;
            } else {
                if (j6 > j7 && j10 >= j6) {
                    j13 = (j10 - j6) + j11;
                } else {
                    j13 = j7;
                }
                j14 = j13;
            }
            C1421x3 c1421x3 = new C1421x3();
            c1421x3.f15266a = g32.f8264b;
            c1421x3.f15267b = str5;
            c1421x3.f15270f = j13;
            c1421x3.e = j14;
            c1421x3.f15268c = j6;
            c1421x3.f15269d = j12;
            c1421x3.g = map;
            c1421x3.f15271h = g32.f8266d;
            return c1421x3;
        }
        return null;
    }

    public static C1471y9 B(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < list.size(); i6++) {
            String str = (String) list.get(i6);
            int i7 = AbstractC1230sp.f14158a;
            String[] split = str.split("=", 2);
            if (split.length != 2) {
                AbstractC0821jb.x("Failed to parse Vorbis comment: ".concat(str));
            } else if (split[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(E0.b(new C0660fo(Base64.decode(split[1], 0))));
                } catch (RuntimeException e) {
                    AbstractC0821jb.A("Failed to parse vorbis picture", e);
                }
            } else {
                arrayList.add(new F0(split[0], split[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C1471y9(arrayList);
    }

    public static C0339Ob C(C0660fo c0660fo) {
        c0660fo.j(1);
        int w5 = c0660fo.w();
        long j6 = c0660fo.f12172b;
        long j7 = w5;
        int i6 = w5 / 18;
        long[] jArr = new long[i6];
        long[] jArr2 = new long[i6];
        int i7 = 0;
        while (true) {
            if (i7 >= i6) {
                break;
            }
            long B5 = c0660fo.B();
            if (B5 == -1) {
                jArr = Arrays.copyOf(jArr, i7);
                jArr2 = Arrays.copyOf(jArr2, i7);
                break;
            }
            jArr[i7] = B5;
            jArr2[i7] = c0660fo.B();
            c0660fo.j(2);
            i7++;
        }
        c0660fo.j((int) ((j6 + j7) - c0660fo.f12172b));
        return new C0339Ob(1, jArr, jArr2);
    }

    public static File D(String str, String str2, File file) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            return new File(O(file, str), str2);
        }
        return null;
    }

    public static String E(String str) {
        int length = str.length();
        int i6 = 0;
        while (i6 < length) {
            char charAt = str.charAt(i6);
            if (charAt >= 'a' && charAt <= 'z') {
                char[] charArray = str.toCharArray();
                while (i6 < length) {
                    char c6 = charArray[i6];
                    if (c6 >= 'a' && c6 <= 'z') {
                        charArray[i6] = (char) (c6 ^ ' ');
                    }
                    i6++;
                }
                return String.valueOf(charArray);
            }
            i6++;
        }
        return str;
    }

    public static String F(String[] strArr, int i6, int i7) {
        int i8 = i7 + i6;
        if (strArr.length < i8) {
            E1.k.e("Unable to construct shingle");
            return "";
        }
        StringBuilder sb = new StringBuilder();
        while (true) {
            int i9 = i8 - 1;
            if (i6 < i9) {
                sb.append(strArr[i6]);
                sb.append(' ');
                i6++;
            } else {
                sb.append(strArr[i9]);
                return sb.toString();
            }
        }
    }

    public static void H(int i6, String str, Throwable th) {
        E1.k.g("Ad failed to load : " + i6);
        com.google.android.gms.ads.internal.util.E.l();
        if (i6 == 3) {
            return;
        }
        A1.r.f67A.g.h(str, th);
    }

    public static void I(MediaFormat mediaFormat, List list) {
        for (int i6 = 0; i6 < list.size(); i6++) {
            mediaFormat.setByteBuffer(Up.j(i6, "csd-"), ByteBuffer.wrap((byte[]) list.get(i6)));
        }
    }

    public static void J(S9 s9, String str, JSONObject jSONObject) {
        String jSONObject2 = jSONObject.toString();
        StringBuilder sb = new StringBuilder("(window.AFMA_ReceiveMessage || function() {})('");
        sb.append(str);
        sb.append("',");
        sb.append(jSONObject2);
        sb.append(");");
        E1.k.d("Dispatching AFMA event: ".concat(sb.toString()));
        s9.e(sb.toString());
    }

    public static boolean K(JSONArray jSONArray, String str) {
        Pattern compile;
        if (jSONArray != null && str != null) {
            for (int i6 = 0; i6 < jSONArray.length(); i6++) {
                String optString = jSONArray.optString(i6);
                try {
                    if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.U9)).booleanValue()) {
                        compile = Pattern.compile(optString, 2);
                    } else {
                        compile = Pattern.compile(optString);
                    }
                } catch (PatternSyntaxException e) {
                    A1.r.f67A.g.i("RtbAdapterMap.hasAtleastOneRegexMatch", e);
                }
                if (compile.matcher(str).lookingAt()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean L(XmlPullParser xmlPullParser, String str) {
        if (xmlPullParser.getEventType() == 3 && xmlPullParser.getName().equals(str)) {
            return true;
        }
        return false;
    }

    public static int M(int i6) {
        if (i6 != 513) {
            if (i6 != 514) {
                if (i6 != 769) {
                    switch (i6) {
                        case 257:
                        case 259:
                            return 1;
                        case 258:
                        case 260:
                            return 2;
                        default:
                            throw new IllegalArgumentException("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString(i6))));
                    }
                }
                return 1;
            }
            return 2;
        }
        return 1;
    }

    public static C0922lo N(C0660fo c0660fo, boolean z5, boolean z6) {
        if (z5) {
            V(3, c0660fo, false);
        }
        c0660fo.a((int) c0660fo.A(), AbstractC1498yt.f15670c);
        long A5 = c0660fo.A();
        String[] strArr = new String[(int) A5];
        for (int i6 = 0; i6 < A5; i6++) {
            strArr[i6] = c0660fo.a((int) c0660fo.A(), AbstractC1498yt.f15670c);
        }
        if (z6 && (c0660fo.u() & 1) == 0) {
            throw C1303ua.a(null, "framing bit expected to be set");
        }
        return new C0922lo(1, strArr);
    }

    public static File O(File file, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file2 = new File(file, str);
        t(file2, false);
        return file2;
    }

    public static void P(ArrayList arrayList, O3 o32) {
        String str = (String) o32.t();
        if (!TextUtils.isEmpty(str)) {
            arrayList.add(str);
        }
    }

    public static boolean Q(String str, CharSequence charSequence) {
        char c6;
        int length = str.length();
        if (str != charSequence) {
            if (length == charSequence.length()) {
                for (int i6 = 0; i6 < length; i6++) {
                    if (str.charAt(i6) == charSequence.charAt(i6) || ((c6 = (char) ((r3 | ' ') - 97)) < 26 && c6 == ((char) ((r4 | ' ') - 97)))) {
                    }
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean R(XmlPullParser xmlPullParser, String str) {
        if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals(str)) {
            return true;
        }
        return false;
    }

    public static String S(int i6) {
        if (i6 != 1) {
            if (i6 == 2) {
                return "SHA-512";
            }
            throw new IllegalArgumentException(Up.j(i6, "Unknown content digest algorthm: "));
        }
        return "SHA-256";
    }

    public static void T(int i6, long j6, String str, int i7, PriorityQueue priorityQueue) {
        R5 r5 = new R5(i7, j6, str);
        if ((priorityQueue.size() != i6 || (((R5) priorityQueue.peek()).f9952c <= i7 && ((R5) priorityQueue.peek()).f9950a <= j6)) && !priorityQueue.contains(r5)) {
            priorityQueue.add(r5);
            if (priorityQueue.size() > i6) {
                priorityQueue.poll();
            }
        }
    }

    public static void U(W2.a aVar, InterfaceC1320ur interfaceC1320ur) {
        if (!((Boolean) O7.f9566c.t()).booleanValue()) {
            return;
        }
        Ov r5 = Ov.r(aVar);
        Cl cl = new Cl(15, interfaceC1320ur);
        r5.a(new Rv(0, r5, cl), AbstractC0257Bd.f7313f);
    }

    public static boolean V(int i6, C0660fo c0660fo, boolean z5) {
        if (c0660fo.n() < 7) {
            if (!z5) {
                throw C1303ua.a(null, "too short header: " + c0660fo.n());
            }
            return false;
        }
        if (c0660fo.u() != i6) {
            if (!z5) {
                throw C1303ua.a(null, "expected header type ".concat(String.valueOf(Integer.toHexString(i6))));
            }
            return false;
        }
        if (c0660fo.u() == 118 && c0660fo.u() == 111 && c0660fo.u() == 114 && c0660fo.u() == 98 && c0660fo.u() == 105 && c0660fo.u() == 115) {
            return true;
        }
        if (z5) {
            return false;
        }
        throw C1303ua.a(null, "expected characters 'vorbis'");
    }

    public static boolean W(File file) {
        boolean z5;
        if (!file.exists()) {
            return true;
        }
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            z5 = true;
            for (File file2 : listFiles) {
                if (file2 != null && W(file2) && z5) {
                    z5 = true;
                } else {
                    z5 = false;
                }
            }
        } else {
            z5 = true;
        }
        if (file.delete() && z5) {
            return true;
        }
        return false;
    }

    public static long X(int i6, String[] strArr) {
        long d6 = (K.d(strArr[0]) + 2147483647L) % 1073807359;
        for (int i7 = 1; i7 < i6; i7++) {
            d6 = (((K.d(strArr[i7]) + 2147483647L) % 1073807359) + ((d6 * 16785407) % 1073807359)) % 1073807359;
        }
        return d6;
    }

    public static long Y(ByteBuffer byteBuffer) {
        long j6 = byteBuffer.getInt();
        if (j6 < 0) {
            return j6 + 4294967296L;
        }
        return j6;
    }

    public static TextView Z(Context context, String str, int i6, int i7, float f6, String str2) {
        TextView textView = new TextView(context);
        textView.setTag(str2);
        f0(textView, -2, -2);
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new TableRow.LayoutParams();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(layoutParams);
        marginLayoutParams.bottomMargin = (int) TypedValue.applyDimension(1, f6, textView.getResources().getDisplayMetrics());
        textView.setLayoutParams(marginLayoutParams);
        textView.setTextAppearance(context, i6);
        textView.setTextColor(i7);
        textView.setText(str);
        return textView;
    }

    public static double a(ByteBuffer byteBuffer) {
        byteBuffer.get(new byte[4]);
        return (((((r0[0] << 24) & (-16777216)) | ((r0[1] << 16) & 16711680)) | (65280 & (r0[2] << 8))) | (r0[3] & 255)) / 1.073741824E9d;
    }

    public static ByteBuffer a0(int i6, ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        int position = byteBuffer.position();
        int i7 = i6 + position;
        if (i7 >= position && i7 <= limit) {
            byteBuffer.limit(i7);
            try {
                ByteBuffer slice = byteBuffer.slice();
                slice.order(byteBuffer.order());
                byteBuffer.position(i7);
                return slice;
            } finally {
                byteBuffer.limit(limit);
            }
        }
        throw new BufferUnderflowException();
    }

    public static float b(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static boolean b0(File file, byte[] bArr) {
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                if (Build.VERSION.SDK_INT >= 34) {
                    file.setReadOnly();
                }
                fileOutputStream2.write(bArr);
                fileOutputStream2.flush();
                a2.b.b(fileOutputStream2);
                return true;
            } catch (IOException unused) {
                fileOutputStream = fileOutputStream2;
                a2.b.b(fileOutputStream);
                return false;
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream2;
                a2.b.b(fileOutputStream);
                throw th;
            }
        } catch (IOException unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static int c(int i6) {
        int i7 = 0;
        while (i6 > 0) {
            i6 >>>= 1;
            i7++;
        }
        return i7;
    }

    public static int c0(Iq iq) {
        int p02 = com.bumptech.glide.d.p0(iq) - 1;
        if (p02 != 0 && p02 != 1) {
            return 23;
        }
        return 7;
    }

    public static long d(int i6, long j6) {
        if (i6 == 1) {
            return j6;
        }
        int i7 = i6 >> 1;
        long j7 = (j6 * j6) % 1073807359;
        if ((i6 & 1) == 0) {
            return d(i7, j7) % 1073807359;
        }
        return ((d(i7, j7) % 1073807359) * j6) % 1073807359;
    }

    public static long d0(ByteBuffer byteBuffer) {
        long Y5 = Y(byteBuffer) << 32;
        if (Y5 >= 0) {
            return Y(byteBuffer) + Y5;
        }
        throw new RuntimeException("I don't know how to deal with UInt64! long is not sufficient and I don't want to use BigInt");
    }

    public static long e(String str) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            return simpleDateFormat.parse(str).getTime();
        } catch (ParseException unused) {
            if (!"0".equals(str) && !"-1".equals(str)) {
                N3.b("Unable to parse dateStr: %s, falling back to 0", str);
                return 0L;
            }
            N3.a("Unable to parse dateStr: %s, falling back to 0", str);
            return 0L;
        }
    }

    public static ByteBuffer e0(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() >= 4) {
            int i6 = byteBuffer.getInt();
            if (i6 >= 0) {
                if (i6 <= byteBuffer.remaining()) {
                    return a0(i6, byteBuffer);
                }
                throw new IOException(Up.i(i6, byteBuffer.remaining(), "Length-prefixed field longer than remaining buffer. Field length: ", ", remaining: "));
            }
            throw new IllegalArgumentException("Negative length");
        }
        throw new IOException(Up.j(byteBuffer.remaining(), "Remaining buffer too short to contain length of length-prefixed field. Remaining: "));
    }

    public static B1.Y0 f(Context context, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Aq aq = (Aq) it.next();
            if (aq.f7243c) {
                arrayList.add(C2149e.f24266i);
            } else {
                arrayList.add(new C2149e(aq.f7241a, aq.f7242b));
            }
        }
        return new B1.Y0(context, (C2149e[]) arrayList.toArray(new C2149e[arrayList.size()]));
    }

    public static void f0(View view, int i6, int i7) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new TableRow.LayoutParams();
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(layoutParams);
        layoutParams2.height = i6;
        layoutParams2.width = i7;
        view.setLayoutParams(layoutParams2);
    }

    public static Bundle g(Pair... pairArr) {
        Bundle bundle = new Bundle();
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14513S1)).booleanValue()) {
            for (int i6 = 0; i6 < 2; i6++) {
                Pair pair = pairArr[i6];
                if (!TextUtils.isEmpty((CharSequence) pair.first) && ((Long) pair.second).longValue() > 0) {
                    bundle.putLong((String) pair.first, ((Long) pair.second).longValue());
                }
            }
        }
        return bundle;
    }

    public static void g0(int i6, byte[] bArr) {
        bArr[1] = (byte) (i6 & 255);
        bArr[2] = (byte) ((i6 >>> 8) & 255);
        bArr[3] = (byte) ((i6 >>> 16) & 255);
        bArr[4] = (byte) (i6 >> 24);
    }

    public static Ms h(Context context, int i6, String str, String str2, V0.b bVar) {
        Ms ms;
        C1277ts c1277ts = new C1277ts(context, i6, str, str2, bVar);
        try {
            ms = (Ms) c1277ts.f14361n.poll(50000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            c1277ts.b(2009, c1277ts.f14364q, e);
            ms = null;
        }
        c1277ts.b(3004, c1277ts.f14364q, null);
        if (ms != null) {
            if (ms.f9383m == 7) {
                V0.b.f3635o = 3;
            } else {
                V0.b.f3635o = 2;
            }
        }
        if (ms == null) {
            return new Ms(null, 1, 1);
        }
        return ms;
    }

    public static void h0(W2.a aVar, RunnableC1496yr runnableC1496yr, InterfaceC1320ur interfaceC1320ur, boolean z5) {
        if (!((Boolean) O7.f9566c.t()).booleanValue()) {
            return;
        }
        Ov r5 = Ov.r(aVar);
        com.bumptech.glide.manager.w wVar = new com.bumptech.glide.manager.w(runnableC1496yr, interfaceC1320ur, z5);
        r5.a(new Rv(0, r5, wVar), AbstractC0257Bd.f7313f);
    }

    public static String i(View view) {
        if (view.isAttachedToWindow()) {
            int visibility = view.getVisibility();
            if (visibility == 8) {
                return "viewGone";
            }
            if (visibility == 4) {
                return "viewInvisible";
            }
            if (visibility != 0) {
                return "viewNotVisible";
            }
            if (view.getAlpha() == 0.0f) {
                return "viewAlphaZero";
            }
            return null;
        }
        return "notAttached";
    }

    public static byte[] i0(ByteBuffer byteBuffer) {
        int i6 = byteBuffer.getInt();
        if (i6 >= 0) {
            if (i6 <= byteBuffer.remaining()) {
                byte[] bArr = new byte[i6];
                byteBuffer.get(bArr);
                return bArr;
            }
            throw new IOException(Up.i(i6, byteBuffer.remaining(), "Underflow while reading length-prefixed value. Length: ", ", available: "));
        }
        throw new IOException("Negative length");
    }

    public static String j(String str) {
        int length = str.length();
        int i6 = 0;
        while (i6 < length) {
            char charAt = str.charAt(i6);
            if (charAt >= 'A' && charAt <= 'Z') {
                char[] charArray = str.toCharArray();
                while (i6 < length) {
                    char c6 = charArray[i6];
                    if (c6 >= 'A' && c6 <= 'Z') {
                        charArray[i6] = (char) (c6 ^ ' ');
                    }
                    i6++;
                }
                return String.valueOf(charArray);
            }
            i6++;
        }
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0048, code lost:
    
        r12 = M(r6);
        r13 = M(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0050, code lost:
    
        if (r12 == 1) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0052, code lost:
    
        if (r13 == 1) goto L141;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static X509Certificate[] j0(ByteBuffer byteBuffer, HashMap hashMap, CertificateFactory certificateFactory) {
        String str;
        Pair create;
        ByteBuffer e02 = e0(byteBuffer);
        ByteBuffer e03 = e0(byteBuffer);
        byte[] i02 = i0(byteBuffer);
        ArrayList arrayList = new ArrayList();
        byte[] bArr = null;
        byte[] bArr2 = null;
        int i6 = -1;
        int i7 = 0;
        while (e03.hasRemaining()) {
            i7++;
            try {
                ByteBuffer e04 = e0(e03);
                if (e04.remaining() >= 8) {
                    int i8 = e04.getInt();
                    arrayList.add(Integer.valueOf(i8));
                    if (i8 != 513 && i8 != 514 && i8 != 769) {
                        switch (i8) {
                            case 257:
                            case 258:
                            case 259:
                            case 260:
                                break;
                            default:
                                continue;
                        }
                    }
                    bArr2 = i0(e04);
                    i6 = i8;
                } else {
                    throw new SecurityException("Signature record too short");
                }
            } catch (IOException e) {
                e = e;
                throw new SecurityException(Up.j(i7, "Failed to parse signature record #"), e);
            } catch (BufferUnderflowException e4) {
                e = e4;
                throw new SecurityException(Up.j(i7, "Failed to parse signature record #"), e);
            }
        }
        if (i6 == -1) {
            if (i7 == 0) {
                throw new SecurityException("No signatures found");
            }
            throw new SecurityException("No supported signatures found");
        }
        if (i6 != 513 && i6 != 514) {
            if (i6 != 769) {
                switch (i6) {
                    case 257:
                    case 258:
                    case 259:
                    case 260:
                        str = "RSA";
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString(i6))));
                }
            } else {
                str = "DSA";
            }
        } else {
            str = "EC";
        }
        if (i6 != 513) {
            if (i6 != 514) {
                if (i6 != 769) {
                    switch (i6) {
                        case 257:
                            create = Pair.create("SHA256withRSA/PSS", new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
                            break;
                        case 258:
                            create = Pair.create("SHA512withRSA/PSS", new PSSParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, 64, 1));
                            break;
                        case 259:
                            create = Pair.create("SHA256withRSA", null);
                            break;
                        case 260:
                            create = Pair.create("SHA512withRSA", null);
                            break;
                        default:
                            throw new IllegalArgumentException("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString(i6))));
                    }
                } else {
                    create = Pair.create("SHA256withDSA", null);
                }
            } else {
                create = Pair.create("SHA512withECDSA", null);
            }
        } else {
            create = Pair.create("SHA256withECDSA", null);
        }
        String str2 = (String) create.first;
        AlgorithmParameterSpec algorithmParameterSpec = (AlgorithmParameterSpec) create.second;
        try {
            PublicKey generatePublic = KeyFactory.getInstance(str).generatePublic(new X509EncodedKeySpec(i02));
            Signature signature = Signature.getInstance(str2);
            signature.initVerify(generatePublic);
            if (algorithmParameterSpec != null) {
                signature.setParameter(algorithmParameterSpec);
            }
            signature.update(e02);
            if (signature.verify(bArr2)) {
                e02.clear();
                ByteBuffer e05 = e0(e02);
                ArrayList arrayList2 = new ArrayList();
                int i9 = 0;
                while (e05.hasRemaining()) {
                    i9++;
                    try {
                        ByteBuffer e06 = e0(e05);
                        if (e06.remaining() >= 8) {
                            int i10 = e06.getInt();
                            arrayList2.add(Integer.valueOf(i10));
                            if (i10 == i6) {
                                bArr = i0(e06);
                            }
                        } else {
                            throw new IOException("Record too short");
                        }
                    } catch (IOException e6) {
                        e = e6;
                        throw new IOException(Up.j(i9, "Failed to parse digest record #"), e);
                    } catch (BufferUnderflowException e7) {
                        e = e7;
                        throw new IOException(Up.j(i9, "Failed to parse digest record #"), e);
                    }
                }
                if (arrayList.equals(arrayList2)) {
                    int M5 = M(i6);
                    byte[] bArr3 = (byte[]) hashMap.put(Integer.valueOf(M5), bArr);
                    if (bArr3 != null && !MessageDigest.isEqual(bArr3, bArr)) {
                        throw new SecurityException(S(M5).concat(" contents digest does not match the digest specified by a preceding signer"));
                    }
                    ByteBuffer e07 = e0(e02);
                    ArrayList arrayList3 = new ArrayList();
                    int i11 = 0;
                    while (e07.hasRemaining()) {
                        i11++;
                        byte[] i03 = i0(e07);
                        try {
                            arrayList3.add(new C1333v3((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(i03)), i03));
                        } catch (CertificateException e8) {
                            throw new SecurityException(Up.j(i11, "Failed to decode certificate #"), e8);
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        if (Arrays.equals(i02, ((X509Certificate) arrayList3.get(0)).getPublicKey().getEncoded())) {
                            return (X509Certificate[]) arrayList3.toArray(new X509Certificate[arrayList3.size()]);
                        }
                        throw new SecurityException("Public key mismatch between certificate and signature record");
                    }
                    throw new SecurityException("No certificates listed");
                }
                throw new SecurityException("Signature algorithms don't match between digests and signatures records");
            }
            throw new SecurityException(String.valueOf(str2).concat(" signature did not verify"));
        } catch (InvalidAlgorithmParameterException e9) {
            e = e9;
            throw new SecurityException(AbstractC1854a.o("Failed to verify ", str2, " signature"), e);
        } catch (InvalidKeyException e10) {
            e = e10;
            throw new SecurityException(AbstractC1854a.o("Failed to verify ", str2, " signature"), e);
        } catch (NoSuchAlgorithmException e11) {
            e = e11;
            throw new SecurityException(AbstractC1854a.o("Failed to verify ", str2, " signature"), e);
        } catch (SignatureException e12) {
            e = e12;
            throw new SecurityException(AbstractC1854a.o("Failed to verify ", str2, " signature"), e);
        } catch (InvalidKeySpecException e13) {
            e = e13;
            throw new SecurityException(AbstractC1854a.o("Failed to verify ", str2, " signature"), e);
        }
    }

    public static String k(JSONObject jSONObject, String str, String str2) {
        JSONArray optJSONArray;
        if (jSONObject != null && (optJSONArray = jSONObject.optJSONArray(str2)) != null) {
            for (int i6 = 0; i6 < optJSONArray.length(); i6++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i6);
                if (optJSONObject != null) {
                    JSONArray optJSONArray2 = optJSONObject.optJSONArray("including");
                    JSONArray optJSONArray3 = optJSONObject.optJSONArray("excluding");
                    if (K(optJSONArray2, str) && !K(optJSONArray3, str)) {
                        return optJSONObject.optString("effective_ad_unit_id", "");
                    }
                }
            }
        }
        return "";
    }

    public static byte[][] k0(int[] iArr, InterfaceC1201s3[] interfaceC1201s3Arr) {
        long j6;
        int i6;
        int length;
        int i7 = 0;
        long j7 = 0;
        while (true) {
            j6 = 1048576;
            if (i7 >= 3) {
                break;
            }
            j7 += (interfaceC1201s3Arr[i7].b() + 1048575) / 1048576;
            i7++;
        }
        if (j7 < 2097151) {
            byte[][] bArr = new byte[iArr.length];
            int i8 = 0;
            while (true) {
                length = iArr.length;
                if (i8 >= length) {
                    break;
                }
                int i9 = (int) j7;
                byte[] bArr2 = new byte[(x(iArr[i8]) * i9) + 5];
                bArr2[0] = 90;
                g0(i9, bArr2);
                bArr[i8] = bArr2;
                i8++;
            }
            byte[] bArr3 = new byte[5];
            bArr3[0] = -91;
            MessageDigest[] messageDigestArr = new MessageDigest[length];
            for (int i10 = 0; i10 < iArr.length; i10++) {
                String S5 = S(iArr[i10]);
                try {
                    messageDigestArr[i10] = MessageDigest.getInstance(S5);
                } catch (NoSuchAlgorithmException e) {
                    throw new RuntimeException(S5.concat(" digest not supported"), e);
                }
            }
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            for (i6 = 3; i11 < i6; i6 = 3) {
                InterfaceC1201s3 interfaceC1201s3 = interfaceC1201s3Arr[i11];
                int i14 = i11;
                long b2 = interfaceC1201s3.b();
                long j8 = 0;
                while (b2 > 0) {
                    int i15 = i12;
                    int min = (int) Math.min(b2, j6);
                    g0(min, bArr3);
                    for (int i16 = 0; i16 < length; i16++) {
                        messageDigestArr[i16].update(bArr3);
                    }
                    try {
                        interfaceC1201s3.a(messageDigestArr, j8, min);
                        int i17 = 0;
                        while (i17 < iArr.length) {
                            int i18 = iArr[i17];
                            byte[] bArr4 = bArr[i17];
                            int x2 = x(i18);
                            InterfaceC1201s3 interfaceC1201s32 = interfaceC1201s3;
                            MessageDigest messageDigest = messageDigestArr[i17];
                            long j9 = b2;
                            int digest = messageDigest.digest(bArr4, (i15 * x2) + 5, x2);
                            if (digest == x2) {
                                i17++;
                                interfaceC1201s3 = interfaceC1201s32;
                                b2 = j9;
                            } else {
                                throw new RuntimeException("Unexpected output size of " + messageDigest.getAlgorithm() + " digest: " + digest);
                            }
                        }
                        InterfaceC1201s3 interfaceC1201s33 = interfaceC1201s3;
                        long j10 = min;
                        j8 += j10;
                        i12 = i15 + 1;
                        b2 -= j10;
                        interfaceC1201s3 = interfaceC1201s33;
                        j6 = 1048576;
                    } catch (IOException e4) {
                        throw new DigestException(Up.i(i15, i13, "Failed to digest chunk #", " of section #"), e4);
                    }
                }
                i13++;
                i11 = i14 + 1;
                j6 = 1048576;
            }
            byte[][] bArr5 = new byte[iArr.length];
            for (int i19 = 0; i19 < iArr.length; i19++) {
                int i20 = iArr[i19];
                byte[] bArr6 = bArr[i19];
                String S6 = S(i20);
                try {
                    bArr5[i19] = MessageDigest.getInstance(S6).digest(bArr6);
                } catch (NoSuchAlgorithmException e6) {
                    throw new RuntimeException(S6.concat(" digest not supported"), e6);
                }
            }
            return bArr5;
        }
        throw new DigestException(Up.m("Too many chunks: ", j7));
    }

    public static String l(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i6 = 0; i6 < attributeCount; i6++) {
            if (xmlPullParser.getAttributeName(i6).equals(str)) {
                return xmlPullParser.getAttributeValue(i6);
            }
        }
        return null;
    }

    public static X509Certificate[][] l0(FileChannel fileChannel, C1245t3 c1245t3) {
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            try {
                ByteBuffer e02 = e0((ByteBuffer) c1245t3.f14206d);
                int i6 = 0;
                while (e02.hasRemaining()) {
                    i6++;
                    try {
                        arrayList.add(j0(e0(e02), hashMap, certificateFactory));
                    } catch (IOException | SecurityException | BufferUnderflowException e) {
                        throw new SecurityException(AbstractC1854a.n(i6, "Failed to parse/verify signer #", " block"), e);
                    }
                }
                if (i6 > 0) {
                    if (!hashMap.isEmpty()) {
                        if (!hashMap.isEmpty()) {
                            long j6 = c1245t3.f14203a;
                            com.google.android.gms.ads.internal.util.x xVar = new com.google.android.gms.ads.internal.util.x(fileChannel, 0L, j6);
                            long j7 = c1245t3.f14205c;
                            long j8 = c1245t3.f14204b;
                            com.google.android.gms.ads.internal.util.x xVar2 = new com.google.android.gms.ads.internal.util.x(fileChannel, j8, j7 - j8);
                            ByteBuffer duplicate = ((ByteBuffer) c1245t3.e).duplicate();
                            duplicate.order(ByteOrder.LITTLE_ENDIAN);
                            K.a0(duplicate);
                            int position = duplicate.position() + 16;
                            if (j6 >= 0 && j6 <= 4294967295L) {
                                duplicate.putInt(duplicate.position() + position, (int) j6);
                                C0922lo c0922lo = new C0922lo(duplicate);
                                int size = hashMap.size();
                                int[] iArr = new int[size];
                                Iterator it = hashMap.keySet().iterator();
                                int i7 = 0;
                                while (it.hasNext()) {
                                    iArr[i7] = ((Integer) it.next()).intValue();
                                    i7++;
                                }
                                try {
                                    byte[][] k02 = k0(iArr, new InterfaceC1201s3[]{xVar, xVar2, c0922lo});
                                    for (int i8 = 0; i8 < size; i8++) {
                                        int i9 = iArr[i8];
                                        if (!MessageDigest.isEqual((byte[]) hashMap.get(Integer.valueOf(i9)), k02[i8])) {
                                            throw new SecurityException(S(i9).concat(" digest of contents did not verify"));
                                        }
                                    }
                                    return (X509Certificate[][]) arrayList.toArray(new X509Certificate[arrayList.size()]);
                                } catch (DigestException e4) {
                                    throw new SecurityException("Failed to compute digest(s) of contents", e4);
                                }
                            }
                            throw new IllegalArgumentException(Up.m("uint32 value of out range: ", j6));
                        }
                        throw new SecurityException("No digests provided");
                    }
                    throw new SecurityException("No content digests found");
                }
                throw new SecurityException("No signers found");
            } catch (IOException e6) {
                throw new SecurityException("Failed to read list of signers", e6);
            }
        } catch (CertificateException e7) {
            throw new RuntimeException("Failed to obtain X.509 CertificateFactory", e7);
        }
    }

    public static HashMap m(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return (HashMap) new ObjectInputStream(new ByteArrayInputStream(Base64.decode(str.getBytes(), 0))).readObject();
            }
            return null;
        } catch (IOException | ClassNotFoundException unused) {
            return null;
        }
    }

    public static void n(W2.a aVar, String str) {
        Gw gw = new Gw(str, 7);
        aVar.a(new Rv(0, aVar, gw), AbstractC0257Bd.f7313f);
    }

    public static void o(Context context, boolean z5) {
        if (z5) {
            E1.k.g("This request is sent from a test device.");
            return;
        }
        E1.f fVar = C0035p.f435f.f436a;
        E1.k.g("Use RequestConfiguration.Builder().setTestDeviceIds(Arrays.asList(\"" + E1.f.o(context) + "\")) to get test ads on this device.");
    }

    public static void p(MediaFormat mediaFormat, String str, int i6) {
        if (i6 != -1) {
            mediaFormat.setInteger(str, i6);
        }
    }

    public static void q(SpannableStringBuilder spannableStringBuilder, Object obj, int i6, int i7) {
        for (Object obj2 : spannableStringBuilder.getSpans(i6, i7, obj.getClass())) {
            if (spannableStringBuilder.getSpanStart(obj2) == i6 && spannableStringBuilder.getSpanEnd(obj2) == i7 && spannableStringBuilder.getSpanFlags(obj2) == 33) {
                spannableStringBuilder.removeSpan(obj2);
            }
        }
        spannableStringBuilder.setSpan(obj, i6, i7, 33);
    }

    public static void r(U1 u12, C0413a2 c0413a2) {
        for (int i6 = 0; i6 < u12.b(); i6++) {
            long v5 = u12.v(i6);
            ArrayList d6 = u12.d(v5);
            if (!d6.isEmpty()) {
                if (i6 != u12.b() - 1) {
                    long v6 = u12.v(i6 + 1) - u12.v(i6);
                    if (v6 > 0) {
                        c0413a2.mo1k(new T1(d6, v5, v6));
                    }
                } else {
                    throw new IllegalStateException();
                }
            }
        }
    }

    public static void s(C1513z7 c1513z7, C1425x7 c1425x7, String... strArr) {
        if (c1425x7 == null) {
            return;
        }
        A1.r.f67A.f75j.getClass();
        c1513z7.c(c1425x7, SystemClock.elapsedRealtime(), strArr);
    }

    public static void t(File file, boolean z5) {
        if (z5 && file.exists() && !file.isDirectory()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
    }

    public static void u(String str) {
        if (((Boolean) AbstractC0550d8.f11756a.t()).booleanValue()) {
            E1.k.d(str);
        }
    }

    public static X509Certificate[][] v(String str) {
        Pair U5;
        RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
        try {
            int i6 = 0;
            if (randomAccessFile.length() < 22) {
                U5 = null;
            } else {
                U5 = K.U(randomAccessFile, 0);
                if (U5 == null) {
                    U5 = K.U(randomAccessFile, 65535);
                }
            }
            if (U5 != null) {
                ByteBuffer byteBuffer = (ByteBuffer) U5.first;
                long longValue = ((Long) U5.second).longValue();
                long j6 = longValue - 20;
                if (j6 >= 0) {
                    randomAccessFile.seek(j6);
                    if (randomAccessFile.readInt() == 1347094023) {
                        throw new Exception("ZIP64 APK not supported");
                    }
                }
                K.a0(byteBuffer);
                long j7 = byteBuffer.getInt(byteBuffer.position() + 16) & 4294967295L;
                if (j7 < longValue) {
                    K.a0(byteBuffer);
                    if (j7 + (byteBuffer.getInt(byteBuffer.position() + 12) & 4294967295L) == longValue) {
                        if (j7 >= 32) {
                            ByteBuffer allocate = ByteBuffer.allocate(24);
                            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                            allocate.order(byteOrder);
                            randomAccessFile.seek(j7 - allocate.capacity());
                            randomAccessFile.readFully(allocate.array(), allocate.arrayOffset(), allocate.capacity());
                            if (allocate.getLong(8) == 2334950737559900225L && allocate.getLong(16) == 3617552046287187010L) {
                                long j8 = allocate.getLong(0);
                                if (j8 >= allocate.capacity() && j8 <= 2147483639) {
                                    int i7 = (int) (j8 + 8);
                                    long j9 = j7 - i7;
                                    if (j9 >= 0) {
                                        ByteBuffer allocate2 = ByteBuffer.allocate(i7);
                                        allocate2.order(byteOrder);
                                        randomAccessFile.seek(j9);
                                        randomAccessFile.readFully(allocate2.array(), allocate2.arrayOffset(), allocate2.capacity());
                                        long j10 = allocate2.getLong(0);
                                        if (j10 == j8) {
                                            Pair create = Pair.create(allocate2, Long.valueOf(j9));
                                            ByteBuffer byteBuffer2 = (ByteBuffer) create.first;
                                            long longValue2 = ((Long) create.second).longValue();
                                            if (byteBuffer2.order() == byteOrder) {
                                                int capacity = byteBuffer2.capacity() - 24;
                                                if (capacity >= 8) {
                                                    int capacity2 = byteBuffer2.capacity();
                                                    if (capacity <= byteBuffer2.capacity()) {
                                                        int limit = byteBuffer2.limit();
                                                        int position = byteBuffer2.position();
                                                        try {
                                                            byteBuffer2.position(0);
                                                            byteBuffer2.limit(capacity);
                                                            byteBuffer2.position(8);
                                                            ByteBuffer slice = byteBuffer2.slice();
                                                            slice.order(byteBuffer2.order());
                                                            while (slice.hasRemaining()) {
                                                                i6++;
                                                                if (slice.remaining() >= 8) {
                                                                    long j11 = slice.getLong();
                                                                    if (j11 >= 4 && j11 <= 2147483647L) {
                                                                        int i8 = (int) j11;
                                                                        int position2 = slice.position() + i8;
                                                                        if (i8 <= slice.remaining()) {
                                                                            if (slice.getInt() == 1896449818) {
                                                                                X509Certificate[][] l02 = l0(randomAccessFile.getChannel(), new C1245t3(a0(i8 - 4, slice), longValue2, j7, longValue, byteBuffer));
                                                                                randomAccessFile.close();
                                                                                try {
                                                                                    randomAccessFile.close();
                                                                                } catch (IOException unused) {
                                                                                }
                                                                                return l02;
                                                                            }
                                                                            ByteBuffer byteBuffer3 = byteBuffer;
                                                                            long j12 = j7;
                                                                            long j13 = longValue;
                                                                            slice.position(position2);
                                                                            longValue = j13;
                                                                            j7 = j12;
                                                                            byteBuffer = byteBuffer3;
                                                                        } else {
                                                                            throw new Exception("APK Signing Block entry #" + i6 + " size out of range: " + i8 + ", available: " + slice.remaining());
                                                                        }
                                                                    } else {
                                                                        throw new Exception("APK Signing Block entry #" + i6 + " size out of range: " + j11);
                                                                    }
                                                                } else {
                                                                    throw new Exception("Insufficient data to read size of APK Signing Block entry #" + i6);
                                                                }
                                                            }
                                                            throw new Exception("No APK Signature Scheme v2 block in APK Signing Block");
                                                        } finally {
                                                            byteBuffer2.position(0);
                                                            byteBuffer2.limit(limit);
                                                            byteBuffer2.position(position);
                                                        }
                                                    }
                                                    throw new IllegalArgumentException("end > capacity: " + capacity + " > " + capacity2);
                                                }
                                                throw new IllegalArgumentException("end < start: " + capacity + " < 8");
                                            }
                                            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
                                        }
                                        throw new Exception("APK Signing Block sizes in header and footer do not match: " + j10 + " vs " + j8);
                                    }
                                    throw new Exception("APK Signing Block offset out of range: " + j9);
                                }
                                throw new Exception("APK Signing Block size out of range: " + j8);
                            }
                            throw new Exception("No APK Signing Block before ZIP Central Directory");
                        }
                        throw new Exception("APK too small for APK Signing Block. ZIP Central Directory offset: " + j7);
                    }
                    throw new Exception("ZIP Central Directory is not immediately followed by End of Central Directory");
                }
                throw new Exception("ZIP Central Directory offset out of range: " + j7 + ". ZIP End of Central Directory offset: " + longValue);
            }
            throw new Exception("Not an APK file: ZIP End of Central Directory record not found in file with " + randomAccessFile.length() + " bytes");
        } catch (Throwable th) {
            try {
                randomAccessFile.close();
            } catch (IOException unused2) {
            }
            throw th;
        }
    }

    public static double w(ByteBuffer byteBuffer) {
        byteBuffer.get(new byte[4]);
        return (((((r0[0] << 24) & (-16777216)) | ((r0[1] << 16) & 16711680)) | (65280 & (r0[2] << 8))) | (r0[3] & 255)) / 65536.0d;
    }

    public static int x(int i6) {
        if (i6 != 1) {
            if (i6 == 2) {
                return 64;
            }
            throw new IllegalArgumentException(Up.j(i6, "Unknown content digest algorthm: "));
        }
        return 32;
    }

    public static long y(C0660fo c0660fo, int i6, int i7) {
        c0660fo.i(i6);
        if (c0660fo.n() >= 5) {
            int p5 = c0660fo.p();
            if ((8388608 & p5) == 0 && ((p5 >> 8) & 8191) == i7 && (p5 & 32) != 0 && c0660fo.u() >= 7 && c0660fo.n() >= 7 && (c0660fo.u() & 16) == 16) {
                byte[] bArr = new byte[6];
                c0660fo.e(bArr, 0, 6);
                long j6 = bArr[0];
                long j7 = bArr[1];
                long j8 = bArr[2];
                long j9 = bArr[3] & 255;
                return ((j6 & 255) << 25) | ((j7 & 255) << 17) | ((j8 & 255) << 9) | (j9 + j9) | ((bArr[4] & 255) >> 7);
            }
            return -9223372036854775807L;
        }
        return -9223372036854775807L;
    }

    public static long z(String str) {
        int i6 = AbstractC1230sp.f14158a;
        String[] split = str.split("\\.", 2);
        long j6 = 0;
        for (String str2 : split[0].split(":", -1)) {
            j6 = (j6 * 60) + Long.parseLong(str2);
        }
        long j7 = j6 * 1000;
        if (split.length == 2) {
            j7 += Long.parseLong(split[1]);
        }
        return j7 * 1000;
    }

    public abstract HashMap G();

    public String toString() {
        switch (this.f9130a) {
            case 8:
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                    objectOutputStream.writeObject(G());
                    objectOutputStream.close();
                    return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
                } catch (IOException unused) {
                    return null;
                }
            default:
                return super.toString();
        }
    }
}
