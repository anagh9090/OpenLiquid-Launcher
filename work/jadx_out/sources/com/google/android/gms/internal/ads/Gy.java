package com.google.android.gms.internal.ads;

import P4.C0104l;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.Provider;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;
import q3.C2030b;

/* loaded from: classes.dex */
public final /* synthetic */ class Gy implements Ex, InterfaceC0466bB, Lt, Ul, InterfaceC0440am {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f8499k;

    public static final QA a(long j6, Object obj) {
        int i6;
        QA qa = (QA) AbstractC1473yB.i(j6, obj);
        if (!((AbstractC0945mA) qa).f13095k) {
            int size = qa.size();
            if (size == 0) {
                i6 = 10;
            } else {
                i6 = size + size;
            }
            QA a6 = qa.a(i6);
            AbstractC1473yB.n(obj, j6, a6);
            return a6;
        }
        return qa;
    }

    public static final ZA f(Object obj, Object obj2) {
        ZA za = (ZA) obj;
        ZA za2 = (ZA) obj2;
        if (!za2.isEmpty()) {
            if (!za.f11139k) {
                za = za.a();
            }
            za.d();
            if (!za2.isEmpty()) {
                za.putAll(za2);
            }
        }
        return za;
    }

    public static String g(byte[] bArr, int i6, int i7) {
        int i8;
        int length = bArr.length;
        if ((((length - i6) - i7) | i6 | i7) >= 0) {
            int i9 = i6 + i7;
            char[] cArr = new char[i7];
            int i10 = 0;
            while (i6 < i9) {
                byte b2 = bArr[i6];
                if (b2 < 0) {
                    break;
                }
                i6++;
                cArr[i10] = (char) b2;
                i10++;
            }
            int i11 = i10;
            while (i6 < i9) {
                int i12 = i6 + 1;
                byte b6 = bArr[i6];
                if (b6 >= 0) {
                    cArr[i11] = (char) b6;
                    i11++;
                    i6 = i12;
                    while (i6 < i9) {
                        byte b7 = bArr[i6];
                        if (b7 >= 0) {
                            i6++;
                            cArr[i11] = (char) b7;
                            i11++;
                        }
                    }
                } else {
                    if (b6 < -32) {
                        if (i12 < i9) {
                            i8 = i11 + 1;
                            i6 += 2;
                            Ct.H(b6, bArr[i12], cArr, i11);
                        } else {
                            throw TA.b();
                        }
                    } else if (b6 < -16) {
                        if (i12 < i9 - 1) {
                            i8 = i11 + 1;
                            int i13 = i6 + 2;
                            i6 += 3;
                            Ct.y(b6, bArr[i12], bArr[i13], cArr, i11);
                        } else {
                            throw TA.b();
                        }
                    } else if (i12 < i9 - 2) {
                        byte b8 = bArr[i12];
                        int i14 = i6 + 3;
                        byte b9 = bArr[i6 + 2];
                        i6 += 4;
                        Ct.i(b6, b8, b9, bArr[i14], cArr, i11);
                        i11 += 2;
                    } else {
                        throw TA.b();
                    }
                    i11 = i8;
                }
            }
            return new String(cArr, 0, i11);
        }
        throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(i6), Integer.valueOf(i7)));
    }

    public static final String h(ByteBuffer byteBuffer, int i6, int i7) {
        int i8;
        if ((((byteBuffer.limit() - i6) - i7) | i6 | i7) >= 0) {
            int i9 = i6 + i7;
            char[] cArr = new char[i7];
            int i10 = 0;
            while (i6 < i9) {
                byte b2 = byteBuffer.get(i6);
                if (b2 < 0) {
                    break;
                }
                i6++;
                cArr[i10] = (char) b2;
                i10++;
            }
            int i11 = i10;
            while (i6 < i9) {
                int i12 = i6 + 1;
                byte b6 = byteBuffer.get(i6);
                if (b6 >= 0) {
                    cArr[i11] = (char) b6;
                    i11++;
                    i6 = i12;
                    while (i6 < i9) {
                        byte b7 = byteBuffer.get(i6);
                        if (b7 >= 0) {
                            i6++;
                            cArr[i11] = (char) b7;
                            i11++;
                        }
                    }
                } else {
                    if (b6 < -32) {
                        if (i12 < i9) {
                            i8 = i11 + 1;
                            i6 += 2;
                            Ct.H(b6, byteBuffer.get(i12), cArr, i11);
                        } else {
                            throw TA.b();
                        }
                    } else if (b6 < -16) {
                        if (i12 < i9 - 1) {
                            i8 = i11 + 1;
                            int i13 = i6 + 2;
                            i6 += 3;
                            Ct.y(b6, byteBuffer.get(i12), byteBuffer.get(i13), cArr, i11);
                        } else {
                            throw TA.b();
                        }
                    } else if (i12 < i9 - 2) {
                        byte b8 = byteBuffer.get(i12);
                        int i14 = i6 + 3;
                        byte b9 = byteBuffer.get(i6 + 2);
                        i6 += 4;
                        Ct.i(b6, b8, b9, byteBuffer.get(i14), cArr, i11);
                        i11 += 2;
                    } else {
                        throw TA.b();
                    }
                    i11 = i8;
                }
            }
            return new String(cArr, 0, i11);
        }
        throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i6), Integer.valueOf(i7)));
    }

    @Override // com.google.android.gms.internal.ads.Lt
    /* renamed from: b */
    public Object mo5b() {
        return new OC();
    }

    @Override // com.google.android.gms.internal.ads.Ex
    public At c(C0758hy c0758hy) {
        if (c0758hy.f12413a.equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
            try {
                AbstractC1296uA abstractC1296uA = c0758hy.f12415c;
                CA ca = CA.f7448a;
                C0772iB c0772iB = C0772iB.f12463c;
                C1284tz A5 = C1284tz.A(abstractC1296uA, CA.f7449b);
                if (A5.x() == 0) {
                    C2030b c2030b = new C2030b(10);
                    c2030b.s(A5.C().h());
                    c2030b.t(A5.B().x());
                    c2030b.f23489m = (C1459xy) Hy.f8678b.b(A5.B().y());
                    c2030b.f23490n = (C1503yy) Hy.f8677a.b(c0758hy.e);
                    C1547zy v5 = c2030b.v();
                    Bt bt = new Bt(8);
                    bt.f7414b = v5;
                    bt.f7415c = C1103pt.v(A5.C().c());
                    bt.f7416d = c0758hy.f12417f;
                    return bt.j();
                }
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            } catch (TA | IllegalArgumentException unused) {
                throw new GeneralSecurityException("Parsing HmacKey failed");
            }
        }
        throw new IllegalArgumentException("Wrong type URL in call to HmacProtoSerialization.parseKey");
    }

    public /* bridge */ Object d(String str, Provider provider) {
        switch (this.f8499k) {
            case 1:
                if (provider == null) {
                    return Cipher.getInstance(str);
                }
                return Cipher.getInstance(str, provider);
            case 2:
                if (provider == null) {
                    return KeyAgreement.getInstance(str);
                }
                return KeyAgreement.getInstance(str, provider);
            case 3:
                if (provider == null) {
                    return KeyFactory.getInstance(str);
                }
                return KeyFactory.getInstance(str, provider);
            case 4:
                if (provider == null) {
                    return KeyPairGenerator.getInstance(str);
                }
                return KeyPairGenerator.getInstance(str, provider);
            case 5:
                if (provider == null) {
                    return Mac.getInstance(str);
                }
                return Mac.getInstance(str, provider);
            case 6:
                if (provider == null) {
                    return MessageDigest.getInstance(str);
                }
                return MessageDigest.getInstance(str, provider);
            default:
                if (provider == null) {
                    return Signature.getInstance(str);
                }
                return Signature.getInstance(str, provider);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0440am
    public void e(Object obj, r rVar) {
    }

    @Override // com.google.android.gms.internal.ads.Ul
    /* renamed from: k */
    public void mo1k(Object obj) {
        int i6 = 1;
        int i7 = 2;
        switch (this.f8499k) {
            case 15:
                HD hd = (HD) obj;
                int i8 = ZC.f11140g0;
                hd.i(hd.l(), 22, new FD(3));
                return;
            case 16:
                HD hd2 = (HD) obj;
                int i9 = ZC.f11140g0;
                hd2.i(hd2.e(), 1, new FD(i6));
                return;
            case 17:
                HD hd3 = (HD) obj;
                int i10 = ZC.f11140g0;
                hd3.i(hd3.e(), 14, new FD(27));
                return;
            case 18:
                HD hd4 = (HD) obj;
                int i11 = ZC.f11140g0;
                hd4.i(hd4.l(), 24, new FD(28));
                return;
            case 19:
                ((HD) obj).m(new PC(2, new C0104l("Player release timed out.", 7), 1003));
                return;
            case 20:
            default:
                return;
            case C0898l7.zzm /* 21 */:
                HD hd5 = (HD) obj;
                hd5.i(hd5.l(), 23, new FD(i7));
                return;
            case 22:
                return;
            case 23:
                return;
            case 24:
                return;
            case 25:
                return;
            case 26:
                return;
            case 27:
                return;
            case 28:
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0466bB
    public C0858kB s(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0466bB
    public boolean u(Class cls) {
        return false;
    }

    public /* synthetic */ Gy(int i6) {
        this.f8499k = i6;
    }

    public /* synthetic */ Gy(int i6, int i7) {
        this.f8499k = 18;
    }

    public /* synthetic */ Gy(C1337v7 c1337v7, int i6) {
        this.f8499k = 16;
    }

    public /* synthetic */ Gy(Z8 z8) {
        this.f8499k = 17;
    }

    public /* synthetic */ Gy(boolean z5) {
        this.f8499k = 21;
    }
}
