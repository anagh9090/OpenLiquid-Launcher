package W0;

import a1.C0156f;
import a1.InterfaceC0151a;
import android.graphics.Bitmap;
import android.util.Log;
import g2.g;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public int[] f3797a;

    /* renamed from: c, reason: collision with root package name */
    public final g f3799c;

    /* renamed from: d, reason: collision with root package name */
    public ByteBuffer f3800d;
    public byte[] e;

    /* renamed from: f, reason: collision with root package name */
    public short[] f3801f;
    public byte[] g;

    /* renamed from: h, reason: collision with root package name */
    public byte[] f3802h;

    /* renamed from: i, reason: collision with root package name */
    public byte[] f3803i;

    /* renamed from: j, reason: collision with root package name */
    public final int[] f3804j;

    /* renamed from: k, reason: collision with root package name */
    public int f3805k;

    /* renamed from: l, reason: collision with root package name */
    public b f3806l;

    /* renamed from: m, reason: collision with root package name */
    public Bitmap f3807m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f3808n;

    /* renamed from: o, reason: collision with root package name */
    public int f3809o;

    /* renamed from: p, reason: collision with root package name */
    public final int f3810p;

    /* renamed from: q, reason: collision with root package name */
    public final int f3811q;

    /* renamed from: r, reason: collision with root package name */
    public final int f3812r;

    /* renamed from: s, reason: collision with root package name */
    public Boolean f3813s;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f3798b = new int[256];

    /* renamed from: t, reason: collision with root package name */
    public Bitmap.Config f3814t = Bitmap.Config.ARGB_8888;

    public d(g gVar, b bVar, ByteBuffer byteBuffer, int i6) {
        byte[] bArr;
        int[] iArr;
        this.f3799c = gVar;
        this.f3806l = new b();
        synchronized (this) {
            try {
                if (i6 > 0) {
                    int highestOneBit = Integer.highestOneBit(i6);
                    int i7 = 0;
                    this.f3809o = 0;
                    this.f3806l = bVar;
                    this.f3805k = -1;
                    ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                    this.f3800d = asReadOnlyBuffer;
                    asReadOnlyBuffer.position(0);
                    this.f3800d.order(ByteOrder.LITTLE_ENDIAN);
                    this.f3808n = false;
                    ArrayList arrayList = bVar.e;
                    int size = arrayList.size();
                    while (true) {
                        if (i7 >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i7);
                        i7++;
                        if (((a) obj).g == 3) {
                            this.f3808n = true;
                            break;
                        }
                    }
                    this.f3810p = highestOneBit;
                    int i8 = bVar.f3788f;
                    this.f3812r = i8 / highestOneBit;
                    int i9 = bVar.g;
                    this.f3811q = i9 / highestOneBit;
                    int i10 = i8 * i9;
                    C0156f c0156f = (C0156f) this.f3799c.f21505m;
                    if (c0156f == null) {
                        bArr = new byte[i10];
                    } else {
                        bArr = (byte[]) c0156f.d(i10, byte[].class);
                    }
                    this.f3803i = bArr;
                    g gVar2 = this.f3799c;
                    int i11 = this.f3812r * this.f3811q;
                    C0156f c0156f2 = (C0156f) gVar2.f21505m;
                    if (c0156f2 == null) {
                        iArr = new int[i11];
                    } else {
                        iArr = (int[]) c0156f2.d(i11, int[].class);
                    }
                    this.f3804j = iArr;
                } else {
                    throw new IllegalArgumentException("Sample size must be >=0, not: " + i6);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Bitmap a() {
        Bitmap.Config config;
        Boolean bool = this.f3813s;
        if (bool != null && !bool.booleanValue()) {
            config = this.f3814t;
        } else {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap a6 = ((InterfaceC0151a) this.f3799c.f21504l).a(this.f3812r, this.f3811q, config);
        a6.setHasAlpha(true);
        return a6;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0030 A[Catch: all -> 0x000e, TryCatch #0 {all -> 0x000e, blocks: (B:3:0x0001, B:5:0x0009, B:8:0x001f, B:13:0x0029, B:15:0x0030, B:17:0x003a, B:18:0x0045, B:19:0x003d, B:20:0x0047, B:22:0x0058, B:23:0x0064, B:26:0x006d, B:28:0x0071, B:32:0x007a, B:34:0x007e, B:36:0x0090, B:38:0x0094, B:39:0x0098, B:42:0x0069, B:44:0x009e, B:47:0x0011, B:49:0x0019, B:50:0x001d), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0058 A[Catch: all -> 0x000e, TryCatch #0 {all -> 0x000e, blocks: (B:3:0x0001, B:5:0x0009, B:8:0x001f, B:13:0x0029, B:15:0x0030, B:17:0x003a, B:18:0x0045, B:19:0x003d, B:20:0x0047, B:22:0x0058, B:23:0x0064, B:26:0x006d, B:28:0x0071, B:32:0x007a, B:34:0x007e, B:36:0x0090, B:38:0x0094, B:39:0x0098, B:42:0x0069, B:44:0x009e, B:47:0x0011, B:49:0x0019, B:50:0x001d), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0071 A[Catch: all -> 0x000e, TRY_LEAVE, TryCatch #0 {all -> 0x000e, blocks: (B:3:0x0001, B:5:0x0009, B:8:0x001f, B:13:0x0029, B:15:0x0030, B:17:0x003a, B:18:0x0045, B:19:0x003d, B:20:0x0047, B:22:0x0058, B:23:0x0064, B:26:0x006d, B:28:0x0071, B:32:0x007a, B:34:0x007e, B:36:0x0090, B:38:0x0094, B:39:0x0098, B:42:0x0069, B:44:0x009e, B:47:0x0011, B:49:0x0019, B:50:0x001d), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007a A[Catch: all -> 0x000e, TRY_ENTER, TryCatch #0 {all -> 0x000e, blocks: (B:3:0x0001, B:5:0x0009, B:8:0x001f, B:13:0x0029, B:15:0x0030, B:17:0x003a, B:18:0x0045, B:19:0x003d, B:20:0x0047, B:22:0x0058, B:23:0x0064, B:26:0x006d, B:28:0x0071, B:32:0x007a, B:34:0x007e, B:36:0x0090, B:38:0x0094, B:39:0x0098, B:42:0x0069, B:44:0x009e, B:47:0x0011, B:49:0x0019, B:50:0x001d), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0069 A[Catch: all -> 0x000e, TryCatch #0 {all -> 0x000e, blocks: (B:3:0x0001, B:5:0x0009, B:8:0x001f, B:13:0x0029, B:15:0x0030, B:17:0x003a, B:18:0x0045, B:19:0x003d, B:20:0x0047, B:22:0x0058, B:23:0x0064, B:26:0x006d, B:28:0x0071, B:32:0x007a, B:34:0x007e, B:36:0x0090, B:38:0x0094, B:39:0x0098, B:42:0x0069, B:44:0x009e, B:47:0x0011, B:49:0x0019, B:50:0x001d), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized Bitmap b() {
        int i6;
        int i7;
        a aVar;
        int[] iArr;
        byte[] bArr;
        try {
            if (this.f3806l.f3786c > 0) {
                if (this.f3805k < 0) {
                }
                i6 = this.f3809o;
                if (i6 != 1 && i6 != 2) {
                    this.f3809o = 0;
                    if (this.e == null) {
                        C0156f c0156f = (C0156f) this.f3799c.f21505m;
                        if (c0156f == null) {
                            bArr = new byte[255];
                        } else {
                            bArr = (byte[]) c0156f.d(255, byte[].class);
                        }
                        this.e = bArr;
                    }
                    a aVar2 = (a) this.f3806l.e.get(this.f3805k);
                    i7 = this.f3805k - 1;
                    if (i7 < 0) {
                        aVar = (a) this.f3806l.e.get(i7);
                    } else {
                        aVar = null;
                    }
                    iArr = aVar2.f3783k;
                    if (iArr != null) {
                        iArr = this.f3806l.f3784a;
                    }
                    this.f3797a = iArr;
                    if (iArr != null) {
                        Log.isLoggable("d", 3);
                        this.f3809o = 1;
                        return null;
                    }
                    if (aVar2.f3779f) {
                        System.arraycopy(iArr, 0, this.f3798b, 0, iArr.length);
                        int[] iArr2 = this.f3798b;
                        this.f3797a = iArr2;
                        iArr2[aVar2.f3780h] = 0;
                        if (aVar2.g == 2 && this.f3805k == 0) {
                            this.f3813s = Boolean.TRUE;
                        }
                    }
                    return d(aVar2, aVar);
                }
                Log.isLoggable("d", 3);
                return null;
            }
            if (Log.isLoggable("d", 3)) {
                int i8 = this.f3806l.f3786c;
            }
            this.f3809o = 1;
            i6 = this.f3809o;
            if (i6 != 1) {
                this.f3809o = 0;
                if (this.e == null) {
                }
                a aVar22 = (a) this.f3806l.e.get(this.f3805k);
                i7 = this.f3805k - 1;
                if (i7 < 0) {
                }
                iArr = aVar22.f3783k;
                if (iArr != null) {
                }
                this.f3797a = iArr;
                if (iArr != null) {
                }
            }
            Log.isLoggable("d", 3);
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void c(Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config != config3 && config != (config2 = Bitmap.Config.RGB_565)) {
            throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
        }
        this.f3814t = config;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0045, code lost:
    
        if (r4.f3791j == r36.f3780h) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap d(a aVar, a aVar2) {
        byte[] bArr;
        int[] iArr;
        boolean z5;
        boolean booleanValue;
        int i6;
        boolean z6;
        int i7;
        int i8;
        int i9;
        int i10;
        int[] iArr2;
        int i11;
        boolean z7;
        boolean z8;
        short[] sArr;
        short s4;
        int i12;
        Bitmap bitmap;
        int i13;
        int i14;
        int i15;
        int[] iArr3 = this.f3804j;
        g gVar = this.f3799c;
        if (aVar2 == null) {
            Bitmap bitmap2 = this.f3807m;
            if (bitmap2 != null) {
                ((InterfaceC0151a) gVar.f21504l).c(bitmap2);
            }
            this.f3807m = null;
            Arrays.fill(iArr3, 0);
        }
        if (aVar2 != null && aVar2.g == 3 && this.f3807m == null) {
            Arrays.fill(iArr3, 0);
        }
        if (aVar2 != null && (i12 = aVar2.g) > 0) {
            if (i12 == 2) {
                if (!aVar.f3779f) {
                    b bVar = this.f3806l;
                    i13 = bVar.f3792k;
                    if (aVar.f3783k != null) {
                    }
                    int i16 = aVar2.f3778d;
                    int i17 = this.f3810p;
                    int i18 = i16 / i17;
                    int i19 = aVar2.f3776b / i17;
                    int i20 = aVar2.f3777c / i17;
                    int i21 = aVar2.f3775a / i17;
                    int i22 = this.f3812r;
                    i14 = (i19 * i22) + i21;
                    i15 = (i18 * i22) + i14;
                    while (i14 < i15) {
                        int i23 = i14 + i20;
                        for (int i24 = i14; i24 < i23; i24++) {
                            iArr3[i24] = i13;
                        }
                        i14 += this.f3812r;
                    }
                }
                i13 = 0;
                int i162 = aVar2.f3778d;
                int i172 = this.f3810p;
                int i182 = i162 / i172;
                int i192 = aVar2.f3776b / i172;
                int i202 = aVar2.f3777c / i172;
                int i212 = aVar2.f3775a / i172;
                int i222 = this.f3812r;
                i14 = (i192 * i222) + i212;
                i15 = (i182 * i222) + i14;
                while (i14 < i15) {
                }
            } else if (i12 == 3 && (bitmap = this.f3807m) != null) {
                int i25 = this.f3812r;
                bitmap.getPixels(iArr3, 0, i25, 0, 0, i25, this.f3811q);
            }
        }
        int[] iArr4 = iArr3;
        this.f3800d.position(aVar.f3782j);
        int i26 = aVar.f3777c * aVar.f3778d;
        byte[] bArr2 = this.f3803i;
        if (bArr2 == null || bArr2.length < i26) {
            C0156f c0156f = (C0156f) gVar.f21505m;
            if (c0156f == null) {
                bArr = new byte[i26];
            } else {
                bArr = (byte[]) c0156f.d(i26, byte[].class);
            }
            this.f3803i = bArr;
        }
        byte[] bArr3 = this.f3803i;
        if (this.f3801f == null) {
            this.f3801f = new short[4096];
        }
        short[] sArr2 = this.f3801f;
        if (this.g == null) {
            this.g = new byte[4096];
        }
        byte[] bArr4 = this.g;
        if (this.f3802h == null) {
            this.f3802h = new byte[4097];
        }
        byte[] bArr5 = this.f3802h;
        int i27 = this.f3800d.get() & 255;
        int i28 = 1 << i27;
        int i29 = i28 + 1;
        int i30 = i28 + 2;
        int i31 = i27 + 1;
        int i32 = (1 << i31) - 1;
        for (int i33 = 0; i33 < i28; i33++) {
            sArr2[i33] = 0;
            bArr4[i33] = (byte) i33;
        }
        byte[] bArr6 = this.e;
        int i34 = i31;
        int i35 = i30;
        int i36 = i32;
        int i37 = 0;
        int i38 = 0;
        int i39 = 0;
        int i40 = 0;
        int i41 = 0;
        int i42 = 0;
        short s5 = -1;
        int i43 = 0;
        int i44 = 0;
        while (true) {
            if (i37 < i26) {
                if (i38 == 0) {
                    int i45 = this.f3800d.get() & 255;
                    if (i45 <= 0) {
                        iArr = iArr4;
                        sArr = sArr2;
                    } else {
                        ByteBuffer byteBuffer = this.f3800d;
                        iArr = iArr4;
                        sArr = sArr2;
                        byteBuffer.get(this.e, 0, Math.min(i45, byteBuffer.remaining()));
                    }
                    if (i45 <= 0) {
                        this.f3809o = 3;
                        break;
                    }
                    i38 = i45;
                    i39 = 0;
                } else {
                    iArr = iArr4;
                    sArr = sArr2;
                }
                i41 += (bArr6[i39] & 255) << i40;
                i39++;
                i38--;
                int i46 = i40 + 8;
                int i47 = i35;
                int i48 = i34;
                short s6 = s5;
                int i49 = i43;
                while (true) {
                    i40 = i46;
                    if (i46 >= i48) {
                        int i50 = i41 & i36;
                        i41 >>= i48;
                        i40 -= i48;
                        if (i50 == i28) {
                            i48 = i31;
                            i47 = i30;
                            i36 = i32;
                            i46 = i40;
                            s6 = -1;
                        } else {
                            if (i50 == i29) {
                                i35 = i47;
                                i34 = i48;
                                s5 = s6;
                                i43 = i49;
                                iArr4 = iArr;
                                sArr2 = sArr;
                                break;
                            }
                            int i51 = i37;
                            if (s6 == -1) {
                                bArr3[i42] = bArr4[i50 == true ? 1 : 0];
                                i42++;
                                i37 = i51 + 1;
                                s6 = i50 == true ? 1 : 0;
                                i49 = s6;
                                i46 = i40;
                            } else {
                                if (i50 >= i47) {
                                    bArr5[i44] = (byte) i49;
                                    i44++;
                                    s4 = s6;
                                } else {
                                    s4 = i50 == true ? 1 : 0;
                                }
                                while (s4 >= i28) {
                                    bArr5[i44] = bArr4[s4];
                                    i44++;
                                    s4 = sArr[s4];
                                }
                                i49 = bArr4[s4] & 255;
                                byte b2 = (byte) i49;
                                bArr3[i42] = b2;
                                while (true) {
                                    i42++;
                                    i51++;
                                    if (i44 <= 0) {
                                        break;
                                    }
                                    i44--;
                                    bArr3[i42] = bArr5[i44];
                                }
                                if (i47 < 4096) {
                                    sArr[i47] = s6;
                                    bArr4[i47] = b2;
                                    i47++;
                                    if ((i47 & i36) == 0 && i47 < 4096) {
                                        i48++;
                                        i36 += i47;
                                    }
                                }
                                i46 = i40;
                                i37 = i51;
                                s6 = i50 == true ? 1 : 0;
                            }
                        }
                    } else {
                        i34 = i48;
                        s5 = s6;
                        i43 = i49;
                        iArr4 = iArr;
                        i35 = i47;
                        sArr2 = sArr;
                        break;
                    }
                }
            } else {
                iArr = iArr4;
                break;
            }
        }
        Arrays.fill(bArr3, i42, i26, (byte) 0);
        if (!aVar.e && this.f3810p == 1) {
            int[] iArr5 = this.f3804j;
            int i52 = aVar.f3778d;
            int i53 = aVar.f3776b;
            int i54 = aVar.f3777c;
            int i55 = aVar.f3775a;
            if (this.f3805k == 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            int i56 = this.f3812r;
            byte[] bArr7 = this.f3803i;
            int[] iArr6 = this.f3797a;
            int i57 = -1;
            for (int i58 = 0; i58 < i52; i58++) {
                int i59 = (i58 + i53) * i56;
                int i60 = i59 + i55;
                int i61 = i60 + i54;
                int i62 = i59 + i56;
                if (i62 < i61) {
                    i61 = i62;
                }
                int i63 = aVar.f3777c * i58;
                while (i60 < i61) {
                    int[] iArr7 = iArr5;
                    int i64 = bArr7[i63];
                    int i65 = i52;
                    int i66 = i64 & 255;
                    if (i66 != i57) {
                        int i67 = iArr6[i66];
                        if (i67 != 0) {
                            iArr7[i60] = i67;
                        } else {
                            i57 = i64;
                        }
                    }
                    i63++;
                    i60++;
                    iArr5 = iArr7;
                    i52 = i65;
                }
            }
            Boolean bool = this.f3813s;
            if ((bool != null && bool.booleanValue()) || (this.f3813s == null && z7 && i57 != -1)) {
                z8 = true;
            } else {
                z8 = false;
            }
            this.f3813s = Boolean.valueOf(z8);
        } else {
            int[] iArr8 = this.f3804j;
            int i68 = aVar.f3778d;
            int i69 = this.f3810p;
            int i70 = i68 / i69;
            int i71 = aVar.f3776b / i69;
            int i72 = aVar.f3777c / i69;
            int i73 = aVar.f3775a / i69;
            if (this.f3805k == 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            int i74 = this.f3812r;
            int i75 = this.f3811q;
            byte[] bArr8 = this.f3803i;
            int[] iArr9 = this.f3797a;
            Boolean bool2 = this.f3813s;
            int i76 = 0;
            int i77 = 1;
            int i78 = 0;
            int i79 = 8;
            while (i78 < i70) {
                int[] iArr10 = iArr8;
                if (aVar.e) {
                    if (i76 >= i70) {
                        i77++;
                        if (i77 != 2) {
                            if (i77 != 3) {
                                if (i77 == 4) {
                                    i76 = 1;
                                    i79 = 2;
                                }
                            } else {
                                i76 = 2;
                                i79 = 4;
                            }
                        } else {
                            i76 = 4;
                        }
                    }
                    i6 = i76 + i79;
                } else {
                    i6 = i76;
                    i76 = i78;
                }
                int i80 = i76 + i71;
                int i81 = i6;
                if (i69 == 1) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (i80 < i75) {
                    int i82 = i80 * i74;
                    int i83 = i82 + i73;
                    boolean z9 = z6;
                    int i84 = i83 + i72;
                    int i85 = i82 + i74;
                    if (i85 < i84) {
                        i84 = i85;
                    }
                    i7 = i70;
                    int i86 = i78 * i69 * aVar.f3777c;
                    if (z9) {
                        int i87 = i83;
                        while (i87 < i84) {
                            int i88 = i87;
                            int i89 = iArr9[bArr8[i86] & 255];
                            if (i89 != 0) {
                                iArr10[i88] = i89;
                            } else if (z5 && bool2 == null) {
                                bool2 = Boolean.TRUE;
                            }
                            i86 += i69;
                            i87 = i88 + 1;
                        }
                    } else {
                        int i90 = ((i84 - i83) * i69) + i86;
                        i8 = i69;
                        int i91 = i83;
                        while (i91 < i84) {
                            int i92 = i84;
                            int i93 = aVar.f3777c;
                            int i94 = i91;
                            int i95 = i86;
                            int i96 = 0;
                            int i97 = 0;
                            int i98 = 0;
                            int i99 = 0;
                            int i100 = 0;
                            while (true) {
                                if (i95 < this.f3810p + i86) {
                                    byte[] bArr9 = this.f3803i;
                                    i9 = i71;
                                    if (i95 >= bArr9.length || i95 >= i90) {
                                        break;
                                    }
                                    int i101 = this.f3797a[bArr9[i95] & 255];
                                    if (i101 != 0) {
                                        i96 += (i101 >> 24) & 255;
                                        i97 += (i101 >> 16) & 255;
                                        i98 += (i101 >> 8) & 255;
                                        i99 += i101 & 255;
                                        i100++;
                                    }
                                    i95++;
                                    i71 = i9;
                                } else {
                                    i9 = i71;
                                    break;
                                }
                            }
                            int i102 = i86 + i93;
                            int i103 = i102;
                            while (i103 < this.f3810p + i102) {
                                byte[] bArr10 = this.f3803i;
                                int i104 = i102;
                                if (i103 >= bArr10.length || i103 >= i90) {
                                    break;
                                }
                                int i105 = this.f3797a[bArr10[i103] & 255];
                                if (i105 != 0) {
                                    i96 += (i105 >> 24) & 255;
                                    i97 += (i105 >> 16) & 255;
                                    i98 += (i105 >> 8) & 255;
                                    i99 += i105 & 255;
                                    i100++;
                                }
                                i103++;
                                i102 = i104;
                            }
                            if (i100 == 0) {
                                i10 = 0;
                            } else {
                                i10 = ((i96 / i100) << 24) | ((i97 / i100) << 16) | ((i98 / i100) << 8) | (i99 / i100);
                            }
                            if (i10 != 0) {
                                iArr10[i94] = i10;
                            } else if (z5 && bool2 == null) {
                                bool2 = Boolean.TRUE;
                            }
                            i86 += i8;
                            i91 = i94 + 1;
                            i84 = i92;
                            i71 = i9;
                        }
                        i78++;
                        iArr8 = iArr10;
                        i76 = i81;
                        i69 = i8;
                        i70 = i7;
                        i71 = i71;
                    }
                } else {
                    i7 = i70;
                }
                i8 = i69;
                i78++;
                iArr8 = iArr10;
                i76 = i81;
                i69 = i8;
                i70 = i7;
                i71 = i71;
            }
            if (this.f3813s == null) {
                if (bool2 == null) {
                    booleanValue = false;
                } else {
                    booleanValue = bool2.booleanValue();
                }
                this.f3813s = Boolean.valueOf(booleanValue);
            }
        }
        if (!this.f3808n || ((i11 = aVar.g) != 0 && i11 != 1)) {
            iArr2 = iArr;
        } else {
            if (this.f3807m == null) {
                this.f3807m = a();
            }
            Bitmap bitmap3 = this.f3807m;
            int i106 = this.f3812r;
            iArr2 = iArr;
            bitmap3.setPixels(iArr2, 0, i106, 0, 0, i106, this.f3811q);
        }
        Bitmap a6 = a();
        int i107 = this.f3812r;
        a6.setPixels(iArr2, 0, i107, 0, 0, i107, this.f3811q);
        return a6;
    }
}
