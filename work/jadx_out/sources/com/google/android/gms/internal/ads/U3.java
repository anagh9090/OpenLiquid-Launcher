package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class U3 {

    /* renamed from: b, reason: collision with root package name */
    public static final Logger f10376b = Logger.getLogger(U3.class.getName());

    /* renamed from: a, reason: collision with root package name */
    public final J4.b f10377a = new J4.b(2);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [com.google.android.gms.internal.ads.qC, com.google.android.gms.internal.ads.Y3] */
    /* JADX WARN: Type inference failed for: r14v0, types: [com.google.android.gms.internal.ads.rC] */
    /* JADX WARN: Type inference failed for: r14v12, types: [com.google.android.gms.internal.ads.rC] */
    public final W3 a(C0650fe c0650fe, AbstractC1166rC abstractC1166rC) {
        int a6;
        ByteBuffer byteBuffer;
        long j6;
        Z3 z32;
        Z3 z33;
        long c6 = c0650fe.c();
        J4.b bVar = this.f10377a;
        ((ByteBuffer) bVar.get()).rewind().limit(8);
        do {
            a6 = c0650fe.a((ByteBuffer) bVar.get());
            byteBuffer = c0650fe.f12124k;
            if (a6 == 8) {
                ((ByteBuffer) bVar.get()).rewind();
                long Y5 = L.Y((ByteBuffer) bVar.get());
                if (Y5 < 8 && Y5 > 1) {
                    Level level = Level.SEVERE;
                    StringBuilder sb = new StringBuilder(80);
                    sb.append("Plausibility check failed: size < 8 (size = ");
                    sb.append(Y5);
                    sb.append("). Stop parsing!");
                    f10376b.logp(level, "com.coremedia.iso.AbstractBoxParser", "parseBox", sb.toString());
                    return null;
                }
                byte[] bArr = new byte[4];
                ((ByteBuffer) bVar.get()).get(bArr);
                try {
                    String str = new String(bArr, "ISO-8859-1");
                    if (Y5 == 1) {
                        ((ByteBuffer) bVar.get()).limit(16);
                        c0650fe.a((ByteBuffer) bVar.get());
                        ((ByteBuffer) bVar.get()).position(8);
                        j6 = L.d0((ByteBuffer) bVar.get()) - 16;
                    } else if (Y5 == 0) {
                        j6 = byteBuffer.limit() - c0650fe.c();
                    } else {
                        j6 = Y5 - 8;
                    }
                    if ("uuid".equals(str)) {
                        ((ByteBuffer) bVar.get()).limit(((ByteBuffer) bVar.get()).limit() + 16);
                        c0650fe.a((ByteBuffer) bVar.get());
                        byte[] bArr2 = new byte[16];
                        for (int position = ((ByteBuffer) bVar.get()).position() - 16; position < ((ByteBuffer) bVar.get()).position(); position++) {
                            bArr2[position - (((ByteBuffer) bVar.get()).position() - 16)] = ((ByteBuffer) bVar.get()).get(position);
                        }
                        j6 -= 16;
                    }
                    long j7 = j6;
                    if (abstractC1166rC instanceof W3) {
                    }
                    if ("moov".equals(str)) {
                        z33 = new AbstractC1166rC();
                    } else {
                        if ("mvhd".equals(str)) {
                            ?? abstractC1123qC = new AbstractC1123qC("mvhd");
                            abstractC1123qC.f11011x = 1.0d;
                            abstractC1123qC.f11012y = 1.0f;
                            abstractC1123qC.f11013z = C1298uC.f14712j;
                            z32 = abstractC1123qC;
                            ((ByteBuffer) bVar.get()).rewind();
                            z32.a(c0650fe, (ByteBuffer) bVar.get(), j7, this);
                            return z32;
                        }
                        z33 = new Z3(str, 0);
                    }
                    z32 = z33;
                    ((ByteBuffer) bVar.get()).rewind();
                    z32.a(c0650fe, (ByteBuffer) bVar.get(), j7, this);
                    return z32;
                } catch (UnsupportedEncodingException e) {
                    throw new RuntimeException(e);
                }
            }
        } while (a6 >= 0);
        byteBuffer.position((int) c6);
        throw new EOFException();
    }
}
