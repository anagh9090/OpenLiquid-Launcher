package g1;

import a1.C0156f;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* renamed from: g1.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1764m implements X0.e {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f21453a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f21454b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    public static int e(InterfaceC1763l interfaceC1763l, C0156f c0156f) {
        boolean z5;
        int i6;
        try {
            int o5 = interfaceC1763l.o();
            if ((o5 & 65496) != 65496 && o5 != 19789 && o5 != 18761) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (!z5) {
                Log.isLoggable("DfltImageHeaderParser", 3);
                return -1;
            }
            while (true) {
                if (interfaceC1763l.m() != 255) {
                    Log.isLoggable("DfltImageHeaderParser", 3);
                    break;
                }
                short m5 = interfaceC1763l.m();
                if (m5 == 218) {
                    break;
                }
                if (m5 == 217) {
                    Log.isLoggable("DfltImageHeaderParser", 3);
                    break;
                }
                i6 = interfaceC1763l.o() - 2;
                if (m5 == 225) {
                    break;
                }
                long j6 = i6;
                if (interfaceC1763l.b(j6) != j6) {
                    Log.isLoggable("DfltImageHeaderParser", 3);
                    break;
                }
            }
            i6 = -1;
            if (i6 == -1) {
                Log.isLoggable("DfltImageHeaderParser", 3);
                return -1;
            }
            byte[] bArr = (byte[]) c0156f.d(i6, byte[].class);
            try {
                return g(interfaceC1763l, bArr, i6);
            } finally {
                c0156f.h(bArr);
            }
        } catch (C1762k unused) {
            return -1;
        }
    }

    public static ImageHeaderParser$ImageType f(InterfaceC1763l interfaceC1763l) {
        boolean z5;
        try {
            int o5 = interfaceC1763l.o();
            if (o5 == 65496) {
                return ImageHeaderParser$ImageType.JPEG;
            }
            int m5 = (o5 << 8) | interfaceC1763l.m();
            if (m5 == 4671814) {
                return ImageHeaderParser$ImageType.GIF;
            }
            int m6 = (m5 << 8) | interfaceC1763l.m();
            if (m6 == -1991225785) {
                interfaceC1763l.b(21L);
                try {
                    if (interfaceC1763l.m() >= 3) {
                        return ImageHeaderParser$ImageType.PNG_A;
                    }
                    return ImageHeaderParser$ImageType.PNG;
                } catch (C1762k unused) {
                    return ImageHeaderParser$ImageType.PNG;
                }
            }
            if (m6 != 1380533830) {
                if (((interfaceC1763l.o() << 16) | interfaceC1763l.o()) != 1718909296) {
                    return ImageHeaderParser$ImageType.UNKNOWN;
                }
                int o6 = (interfaceC1763l.o() << 16) | interfaceC1763l.o();
                if (o6 == 1635150195) {
                    return ImageHeaderParser$ImageType.ANIMATED_AVIF;
                }
                int i6 = 0;
                if (o6 == 1635150182) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                interfaceC1763l.b(4L);
                int i7 = m6 - 16;
                if (i7 % 4 == 0) {
                    while (i6 < 5 && i7 > 0) {
                        int o7 = (interfaceC1763l.o() << 16) | interfaceC1763l.o();
                        if (o7 == 1635150195) {
                            return ImageHeaderParser$ImageType.ANIMATED_AVIF;
                        }
                        if (o7 == 1635150182) {
                            z5 = true;
                        }
                        i6++;
                        i7 -= 4;
                    }
                }
                if (z5) {
                    return ImageHeaderParser$ImageType.AVIF;
                }
                return ImageHeaderParser$ImageType.UNKNOWN;
            }
            interfaceC1763l.b(4L);
            if (((interfaceC1763l.o() << 16) | interfaceC1763l.o()) != 1464156752) {
                return ImageHeaderParser$ImageType.UNKNOWN;
            }
            int o8 = (interfaceC1763l.o() << 16) | interfaceC1763l.o();
            if ((o8 & (-256)) != 1448097792) {
                return ImageHeaderParser$ImageType.UNKNOWN;
            }
            int i8 = o8 & 255;
            if (i8 == 88) {
                interfaceC1763l.b(4L);
                short m7 = interfaceC1763l.m();
                if ((m7 & 2) != 0) {
                    return ImageHeaderParser$ImageType.ANIMATED_WEBP;
                }
                if ((m7 & 16) != 0) {
                    return ImageHeaderParser$ImageType.WEBP_A;
                }
                return ImageHeaderParser$ImageType.WEBP;
            }
            if (i8 == 76) {
                interfaceC1763l.b(4L);
                if ((interfaceC1763l.m() & 8) != 0) {
                    return ImageHeaderParser$ImageType.WEBP_A;
                }
                return ImageHeaderParser$ImageType.WEBP;
            }
            return ImageHeaderParser$ImageType.WEBP;
        } catch (C1762k unused2) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
    }

    public static int g(InterfaceC1763l interfaceC1763l, byte[] bArr, int i6) {
        boolean z5;
        short s4;
        ByteOrder byteOrder;
        int i7;
        short s5;
        short s6;
        short s7;
        int i8;
        if (interfaceC1763l.s(i6, bArr) != i6) {
            Log.isLoggable("DfltImageHeaderParser", 3);
            return -1;
        }
        byte[] bArr2 = f21453a;
        if (bArr != null && i6 > bArr2.length) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            int i9 = 0;
            while (true) {
                if (i9 >= bArr2.length) {
                    break;
                }
                if (bArr[i9] != bArr2[i9]) {
                    z5 = false;
                    break;
                }
                i9++;
            }
        }
        if (z5) {
            ByteBuffer byteBuffer = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i6);
            if (byteBuffer.remaining() - 6 >= 2) {
                s4 = byteBuffer.getShort(6);
            } else {
                s4 = -1;
            }
            if (s4 != 18761) {
                if (s4 != 19789) {
                    Log.isLoggable("DfltImageHeaderParser", 3);
                    byteOrder = ByteOrder.BIG_ENDIAN;
                } else {
                    byteOrder = ByteOrder.BIG_ENDIAN;
                }
            } else {
                byteOrder = ByteOrder.LITTLE_ENDIAN;
            }
            byteBuffer.order(byteOrder);
            if (byteBuffer.remaining() - 10 >= 4) {
                i7 = byteBuffer.getInt(10);
            } else {
                i7 = -1;
            }
            int i10 = i7 + 6;
            if (byteBuffer.remaining() - i10 >= 2) {
                s5 = byteBuffer.getShort(i10);
            } else {
                s5 = -1;
            }
            for (int i11 = 0; i11 < s5; i11++) {
                int i12 = (i11 * 12) + i7 + 8;
                if (byteBuffer.remaining() - i12 >= 2) {
                    s6 = byteBuffer.getShort(i12);
                } else {
                    s6 = -1;
                }
                if (s6 == 274) {
                    int i13 = i12 + 2;
                    if (byteBuffer.remaining() - i13 >= 2) {
                        s7 = byteBuffer.getShort(i13);
                    } else {
                        s7 = -1;
                    }
                    if (s7 >= 1 && s7 <= 12) {
                        int i14 = i12 + 4;
                        if (byteBuffer.remaining() - i14 >= 4) {
                            i8 = byteBuffer.getInt(i14);
                        } else {
                            i8 = -1;
                        }
                        if (i8 < 0) {
                            Log.isLoggable("DfltImageHeaderParser", 3);
                        } else {
                            Log.isLoggable("DfltImageHeaderParser", 3);
                            int i15 = i8 + f21454b[s7];
                            if (i15 > 4) {
                                Log.isLoggable("DfltImageHeaderParser", 3);
                            } else {
                                int i16 = i12 + 8;
                                if (i16 >= 0 && i16 <= byteBuffer.remaining()) {
                                    if (i15 >= 0 && i15 + i16 <= byteBuffer.remaining()) {
                                        if (byteBuffer.remaining() - i16 < 2) {
                                            return -1;
                                        }
                                        return byteBuffer.getShort(i16);
                                    }
                                    Log.isLoggable("DfltImageHeaderParser", 3);
                                } else {
                                    Log.isLoggable("DfltImageHeaderParser", 3);
                                }
                            }
                        }
                    } else {
                        Log.isLoggable("DfltImageHeaderParser", 3);
                    }
                }
            }
            return -1;
        }
        Log.isLoggable("DfltImageHeaderParser", 3);
        return -1;
    }

    @Override // X0.e
    public final ImageHeaderParser$ImageType a(ByteBuffer byteBuffer) {
        s1.f.c(byteBuffer, "Argument must not be null");
        return f(new C1761j(byteBuffer));
    }

    @Override // X0.e
    public final int b(ByteBuffer byteBuffer, C0156f c0156f) {
        C1761j c1761j = new C1761j(byteBuffer);
        s1.f.c(c0156f, "Argument must not be null");
        return e(c1761j, c0156f);
    }

    @Override // X0.e
    public final ImageHeaderParser$ImageType c(InputStream inputStream) {
        return f(new com.luutinhit.launcherios.activity.u(6, inputStream));
    }

    @Override // X0.e
    public final int d(InputStream inputStream, C0156f c0156f) {
        com.luutinhit.launcherios.activity.u uVar = new com.luutinhit.launcherios.activity.u(6, inputStream);
        s1.f.c(c0156f, "Argument must not be null");
        return e(uVar, c0156f);
    }
}
