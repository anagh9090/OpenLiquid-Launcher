package W0;

import android.util.Log;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: b, reason: collision with root package name */
    public ByteBuffer f3794b;

    /* renamed from: c, reason: collision with root package name */
    public b f3795c;

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f3793a = new byte[256];

    /* renamed from: d, reason: collision with root package name */
    public int f3796d = 0;

    public final boolean a() {
        if (this.f3795c.f3785b != 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r6v29, types: [W0.a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v37, types: [W0.a, java.lang.Object] */
    public final b b() {
        boolean z5;
        boolean z6;
        boolean z7;
        byte[] bArr;
        boolean z8;
        if (this.f3794b != null) {
            if (a()) {
                return this.f3795c;
            }
            StringBuilder sb = new StringBuilder();
            for (int i6 = 0; i6 < 6; i6++) {
                sb.append((char) c());
            }
            if (!sb.toString().startsWith("GIF")) {
                this.f3795c.f3785b = 1;
            } else {
                this.f3795c.f3788f = this.f3794b.getShort();
                this.f3795c.g = this.f3794b.getShort();
                int c6 = c();
                b bVar = this.f3795c;
                if ((c6 & 128) != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                bVar.f3789h = z5;
                bVar.f3790i = (int) Math.pow(2.0d, (c6 & 7) + 1);
                this.f3795c.f3791j = c();
                b bVar2 = this.f3795c;
                c();
                bVar2.getClass();
                if (this.f3795c.f3789h && !a()) {
                    b bVar3 = this.f3795c;
                    bVar3.f3784a = e(bVar3.f3790i);
                    b bVar4 = this.f3795c;
                    bVar4.f3792k = bVar4.f3784a[bVar4.f3791j];
                }
            }
            if (!a()) {
                boolean z9 = false;
                while (!z9 && !a() && this.f3795c.f3786c <= Integer.MAX_VALUE) {
                    int c7 = c();
                    if (c7 != 33) {
                        if (c7 != 44) {
                            if (c7 != 59) {
                                this.f3795c.f3785b = 1;
                            } else {
                                z9 = true;
                            }
                        } else {
                            b bVar5 = this.f3795c;
                            if (bVar5.f3787d == null) {
                                bVar5.f3787d = new Object();
                            }
                            bVar5.f3787d.f3775a = this.f3794b.getShort();
                            this.f3795c.f3787d.f3776b = this.f3794b.getShort();
                            this.f3795c.f3787d.f3777c = this.f3794b.getShort();
                            this.f3795c.f3787d.f3778d = this.f3794b.getShort();
                            int c8 = c();
                            if ((c8 & 128) != 0) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            int pow = (int) Math.pow(2.0d, (c8 & 7) + 1);
                            a aVar = this.f3795c.f3787d;
                            if ((c8 & 64) != 0) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            aVar.e = z7;
                            if (z6) {
                                aVar.f3783k = e(pow);
                            } else {
                                aVar.f3783k = null;
                            }
                            this.f3795c.f3787d.f3782j = this.f3794b.position();
                            c();
                            f();
                            if (!a()) {
                                b bVar6 = this.f3795c;
                                bVar6.f3786c++;
                                bVar6.e.add(bVar6.f3787d);
                            }
                        }
                    } else {
                        int c9 = c();
                        if (c9 != 1) {
                            if (c9 != 249) {
                                if (c9 != 254) {
                                    if (c9 != 255) {
                                        f();
                                    } else {
                                        d();
                                        StringBuilder sb2 = new StringBuilder();
                                        int i7 = 0;
                                        while (true) {
                                            bArr = this.f3793a;
                                            if (i7 >= 11) {
                                                break;
                                            }
                                            sb2.append((char) bArr[i7]);
                                            i7++;
                                        }
                                        if (sb2.toString().equals("NETSCAPE2.0")) {
                                            do {
                                                d();
                                                if (bArr[0] == 1) {
                                                    byte b2 = bArr[1];
                                                    byte b6 = bArr[2];
                                                    this.f3795c.getClass();
                                                }
                                                if (this.f3796d > 0) {
                                                }
                                            } while (!a());
                                        } else {
                                            f();
                                        }
                                    }
                                } else {
                                    f();
                                }
                            } else {
                                this.f3795c.f3787d = new Object();
                                c();
                                int c10 = c();
                                a aVar2 = this.f3795c.f3787d;
                                int i8 = (c10 & 28) >> 2;
                                aVar2.g = i8;
                                if (i8 == 0) {
                                    aVar2.g = 1;
                                }
                                if ((c10 & 1) != 0) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                aVar2.f3779f = z8;
                                short s4 = this.f3794b.getShort();
                                if (s4 < 2) {
                                    s4 = 10;
                                }
                                a aVar3 = this.f3795c.f3787d;
                                aVar3.f3781i = s4 * 10;
                                aVar3.f3780h = c();
                                c();
                            }
                        } else {
                            f();
                        }
                    }
                }
                b bVar7 = this.f3795c;
                if (bVar7.f3786c < 0) {
                    bVar7.f3785b = 1;
                }
            }
            return this.f3795c;
        }
        throw new IllegalStateException("You must call setData() before parseHeader()");
    }

    public final int c() {
        try {
            return this.f3794b.get() & 255;
        } catch (Exception unused) {
            this.f3795c.f3785b = 1;
            return 0;
        }
    }

    public final void d() {
        int c6 = c();
        this.f3796d = c6;
        if (c6 > 0) {
            int i6 = 0;
            while (true) {
                try {
                    int i7 = this.f3796d;
                    if (i6 < i7) {
                        int i8 = i7 - i6;
                        this.f3794b.get(this.f3793a, i6, i8);
                        i6 += i8;
                    } else {
                        return;
                    }
                } catch (Exception unused) {
                    Log.isLoggable("GifHeaderParser", 3);
                    this.f3795c.f3785b = 1;
                    return;
                }
            }
        }
    }

    public final int[] e(int i6) {
        byte[] bArr = new byte[i6 * 3];
        int[] iArr = null;
        try {
            this.f3794b.get(bArr);
            iArr = new int[256];
            int i7 = 0;
            int i8 = 0;
            while (i7 < i6) {
                int i9 = bArr[i8] & 255;
                int i10 = i8 + 2;
                int i11 = bArr[i8 + 1] & 255;
                i8 += 3;
                int i12 = i7 + 1;
                iArr[i7] = (i11 << 8) | (i9 << 16) | (-16777216) | (bArr[i10] & 255);
                i7 = i12;
            }
            return iArr;
        } catch (BufferUnderflowException unused) {
            Log.isLoggable("GifHeaderParser", 3);
            this.f3795c.f3785b = 1;
            return iArr;
        }
    }

    public final void f() {
        int c6;
        do {
            c6 = c();
            this.f3794b.position(Math.min(this.f3794b.position() + c6, this.f3794b.limit()));
        } while (c6 > 0);
    }
}
