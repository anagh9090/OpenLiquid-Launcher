package k1;

import X0.i;
import X0.k;
import Z0.z;
import a1.C0156f;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* renamed from: k1.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1863h implements k {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f21993a;

    /* renamed from: b, reason: collision with root package name */
    public final C1856a f21994b;

    /* renamed from: c, reason: collision with root package name */
    public final C0156f f21995c;

    public C1863h(ArrayList arrayList, C1856a c1856a, C0156f c0156f) {
        this.f21993a = arrayList;
        this.f21994b = c1856a;
        this.f21995c = c0156f;
    }

    @Override // X0.k
    public final z a(Object obj, int i6, int i7, i iVar) {
        byte[] bArr;
        InputStream inputStream = (InputStream) obj;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr2 = new byte[16384];
            while (true) {
                int read = inputStream.read(bArr2);
                if (read == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr2, 0, read);
            }
            byteArrayOutputStream.flush();
            bArr = byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            Log.isLoggable("StreamGifDecoder", 5);
            bArr = null;
        }
        if (bArr == null) {
            return null;
        }
        return this.f21994b.a(ByteBuffer.wrap(bArr), i6, i7, iVar);
    }

    @Override // X0.k
    public final boolean b(Object obj, i iVar) {
        InputStream inputStream = (InputStream) obj;
        if (!((Boolean) iVar.c(AbstractC1862g.f21992b)).booleanValue() && e2.e.y(this.f21993a, inputStream, this.f21995c) == ImageHeaderParser$ImageType.GIF) {
            return true;
        }
        return false;
    }
}
