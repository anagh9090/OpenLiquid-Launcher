package com.google.android.gms.internal.ads;

import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: com.google.android.gms.internal.ads.e1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0586e1 implements InterfaceC1155r1, Vs {

    /* renamed from: n, reason: collision with root package name */
    public static final long[] f11933n = {128, 64, 32, 16, 8, 4, 2, 1};

    /* renamed from: o, reason: collision with root package name */
    public static final byte[] f11934o = {79, 103, 103, 83, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 28, -43, -59, -9, 1, 19, 79, 112, 117, 115, 72, 101, 97, 100, 1, 2, 56, 1, Byte.MIN_VALUE, -69, 0, 0, 0, 0, 0};

    /* renamed from: p, reason: collision with root package name */
    public static final byte[] f11935p = {79, 103, 103, 83, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 11, -103, 87, 83, 1, 16, 79, 112, 117, 115, 84, 97, 103, 115, 0, 0, 0, 0, 0, 0, 0, 0};

    /* renamed from: k, reason: collision with root package name */
    public int f11936k;

    /* renamed from: l, reason: collision with root package name */
    public int f11937l;

    /* renamed from: m, reason: collision with root package name */
    public Object f11938m;

    public C0586e1(int i6) {
        switch (i6) {
            case 5:
                this.f11938m = new C1064oy();
                this.f11936k = 8000;
                this.f11937l = 8000;
                return;
            default:
                this.f11938m = new byte[8];
                return;
        }
    }

    public static long d(int i6, boolean z5, byte[] bArr) {
        long j6 = bArr[0] & 255;
        if (z5) {
            j6 &= ~f11933n[i6 - 1];
        }
        for (int i7 = 1; i7 < i6; i7++) {
            j6 = (j6 << 8) | (bArr[i7] & 255);
        }
        return j6;
    }

    public static final void g(ByteBuffer byteBuffer, long j6, int i6, int i7, boolean z5) {
        byte b2;
        byteBuffer.put((byte) 79);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 83);
        boolean z6 = false;
        byteBuffer.put((byte) 0);
        if (true != z5) {
            b2 = 0;
        } else {
            b2 = 2;
        }
        byteBuffer.put(b2);
        byteBuffer.putLong(j6);
        byteBuffer.putInt(0);
        byteBuffer.putInt(i6);
        byteBuffer.putInt(0);
        long j7 = i7;
        if ((j7 >> 8) == 0) {
            z6 = true;
        }
        Ct.S(z6, "out of range: %s", j7);
        byteBuffer.put((byte) j7);
    }

    public String a(ArrayList arrayList, ArrayList arrayList2) {
        int i6;
        String str;
        Collections.sort(arrayList2, new B2(4));
        HashSet hashSet = new HashSet();
        loop0: for (int i7 = 0; i7 < arrayList2.size(); i7++) {
            String[] split = Normalizer.normalize((CharSequence) arrayList.get(((O5) arrayList2.get(i7)).e), Normalizer.Form.NFKC).toLowerCase(Locale.US).split("\n");
            if (split.length != 0) {
                for (int i8 = 0; i8 < split.length; i8++) {
                    String str2 = split[i8];
                    if (str2.contains("'")) {
                        StringBuilder sb = new StringBuilder(str2);
                        int i9 = 1;
                        boolean z5 = false;
                        while (true) {
                            int i10 = i9 + 2;
                            if (i10 > sb.length()) {
                                break;
                            }
                            if (sb.charAt(i9) == '\'') {
                                if (sb.charAt(i9 - 1) != ' ') {
                                    int i11 = i9 + 1;
                                    if ((sb.charAt(i11) == 's' || sb.charAt(i11) == 'S') && (i10 == sb.length() || sb.charAt(i10) == ' ')) {
                                        sb.insert(i9, ' ');
                                        i9 = i10;
                                        z5 = true;
                                    }
                                }
                                sb.setCharAt(i9, ' ');
                                z5 = true;
                            }
                            i9++;
                        }
                        if (z5) {
                            str = sb.toString();
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            str2 = str;
                        }
                    }
                    String[] x2 = K.x(str2, true);
                    int length = x2.length;
                    int i12 = this.f11937l;
                    if (length >= i12) {
                        int i13 = 0;
                        while (true) {
                            int length2 = x2.length;
                            i6 = this.f11936k;
                            if (i13 >= length2) {
                                break;
                            }
                            String str3 = "";
                            for (int i14 = 0; i14 < i12; i14++) {
                                int i15 = i13 + i14;
                                if (i15 >= x2.length) {
                                    break;
                                }
                                if (i14 > 0) {
                                    str3 = str3.concat(" ");
                                }
                                str3 = str3.concat(String.valueOf(x2[i15]));
                            }
                            hashSet.add(str3);
                            if (hashSet.size() >= i6) {
                                break loop0;
                            }
                            i13++;
                        }
                        if (hashSet.size() >= i6) {
                            break loop0;
                        }
                    }
                }
            }
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(4096);
        Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 10);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            try {
                base64OutputStream.write(((S5) this.f11938m).i1((String) it.next()));
            } catch (IOException unused) {
                E1.k.f();
            }
        }
        try {
            base64OutputStream.close();
        } catch (IOException unused2) {
            E1.k.f();
        }
        try {
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toString();
        } catch (IOException unused3) {
            E1.k.f();
            return "";
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1155r1
    public int b() {
        return this.f11936k;
    }

    public void c(YB yb, List list) {
        int i6;
        int i7;
        ByteBuffer byteBuffer;
        byte b2;
        boolean z5;
        ByteBuffer byteBuffer2 = yb.e;
        byteBuffer2.getClass();
        if (byteBuffer2.limit() - yb.e.position() == 0) {
            return;
        }
        byte[] bArr = null;
        if (this.f11936k == 2 && (list.size() == 1 || list.size() == 3)) {
            bArr = (byte[]) list.get(0);
        }
        ByteBuffer byteBuffer3 = yb.e;
        int position = byteBuffer3.position();
        int limit = byteBuffer3.limit();
        int i8 = limit - position;
        int i9 = (i8 + 255) / 255;
        int i10 = i9 + 27 + i8;
        if (this.f11936k == 2) {
            if (bArr != null) {
                i6 = bArr.length + 28;
            } else {
                i6 = 47;
            }
            i10 += i6 + 44;
        } else {
            i6 = 0;
        }
        if (((ByteBuffer) this.f11938m).capacity() < i10) {
            this.f11938m = ByteBuffer.allocate(i10).order(ByteOrder.LITTLE_ENDIAN);
        } else {
            ((ByteBuffer) this.f11938m).clear();
        }
        ByteBuffer byteBuffer4 = (ByteBuffer) this.f11938m;
        if (this.f11936k == 2) {
            if (bArr != null) {
                byteBuffer = byteBuffer4;
                g(byteBuffer, 0L, 0, 1, true);
                int length = bArr.length;
                i7 = position;
                long j6 = length;
                if ((j6 >> 8) == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                Ct.S(z5, "out of range: %s", j6);
                byteBuffer.put((byte) j6);
                byteBuffer.put(bArr);
                int i11 = length + 28;
                byteBuffer.putInt(22, AbstractC1230sp.m(byteBuffer.arrayOffset(), i11, 0, byteBuffer.array()));
                byteBuffer.position(i11);
            } else {
                i7 = position;
                byteBuffer = byteBuffer4;
                byteBuffer.put(f11934o);
            }
            byteBuffer.put(f11935p);
        } else {
            i7 = position;
            byteBuffer = byteBuffer4;
        }
        byte b6 = byteBuffer3.get(0);
        if (byteBuffer3.limit() > 1) {
            b2 = byteBuffer3.get(1);
        } else {
            b2 = 0;
        }
        int X5 = this.f11937l + ((int) ((K.X(b6, b2) * 48000) / 1000000));
        this.f11937l = X5;
        ByteBuffer byteBuffer5 = byteBuffer;
        g(byteBuffer5, X5, this.f11936k, i9, false);
        for (int i12 = 0; i12 < i9; i12++) {
            if (i8 >= 255) {
                byteBuffer5.put((byte) -1);
                i8 -= 255;
            } else {
                byteBuffer5.put((byte) i8);
                i8 = 0;
            }
        }
        for (int i13 = i7; i13 < limit; i13++) {
            byteBuffer5.put(byteBuffer3.get(i13));
        }
        byteBuffer3.position(byteBuffer3.limit());
        byteBuffer5.flip();
        if (this.f11936k == 2) {
            byteBuffer5.putInt(i6 + 66, AbstractC1230sp.m(byteBuffer5.arrayOffset() + i6 + 44, byteBuffer5.limit() - byteBuffer5.position(), 0, byteBuffer5.array()));
        } else {
            byteBuffer5.putInt(22, AbstractC1230sp.m(byteBuffer5.arrayOffset(), byteBuffer5.limit() - byteBuffer5.position(), 0, byteBuffer5.array()));
        }
        this.f11936k++;
        this.f11938m = byteBuffer5;
        yb.j();
        yb.k(((ByteBuffer) this.f11938m).remaining());
        yb.e.put((ByteBuffer) this.f11938m);
        yb.l();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1155r1
    public int e() {
        return this.f11937l;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1155r1
    public int f() {
        int i6 = this.f11936k;
        if (i6 == -1) {
            return ((C0660fo) this.f11938m).x();
        }
        return i6;
    }

    public long h(B b2, boolean z5, boolean z6, int i6) {
        int i7;
        int i8 = this.f11936k;
        byte[] bArr = (byte[]) this.f11938m;
        if (i8 == 0) {
            if (!b2.C(bArr, 0, 1, z5)) {
                return -1L;
            }
            int i9 = bArr[0] & 255;
            int i10 = 0;
            while (true) {
                if (i10 < 8) {
                    i7 = i10 + 1;
                    if ((f11933n[i10] & i9) != 0) {
                        break;
                    }
                    i10 = i7;
                } else {
                    i7 = -1;
                    break;
                }
            }
            this.f11937l = i7;
            if (i7 != -1) {
                this.f11936k = 1;
            } else {
                throw new IllegalStateException("No valid varint length mask found");
            }
        }
        int i11 = this.f11937l;
        if (i11 > i6) {
            this.f11936k = 0;
            return -2L;
        }
        if (i11 != 1) {
            b2.C(bArr, 1, i11 - 1, false);
        }
        this.f11936k = 0;
        return d(this.f11937l, z6, bArr);
    }

    @Override // com.google.android.gms.internal.ads.Vs
    /* renamed from: b */
    public InterfaceC0447at mo2b() {
        return new Kw(null, this.f11936k, this.f11937l, false, (C1064oy) this.f11938m);
    }
}
