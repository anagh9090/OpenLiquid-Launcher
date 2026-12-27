package d1;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Base64;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* renamed from: d1.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1702B implements t, X0.b {

    /* renamed from: l, reason: collision with root package name */
    public static final C1702B f21044l = new C1702B(0);

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f21045k;

    public /* synthetic */ C1702B(int i6) {
        this.f21045k = i6;
    }

    public static ByteArrayInputStream a(String str) {
        if (str.startsWith("data:image")) {
            int indexOf = str.indexOf(44);
            if (indexOf != -1) {
                if (str.substring(0, indexOf).endsWith(";base64")) {
                    return new ByteArrayInputStream(Base64.decode(str.substring(indexOf + 1), 0));
                }
                throw new IllegalArgumentException("Not a base64 image data URL.");
            }
            throw new IllegalArgumentException("Missing comma in data URL.");
        }
        throw new IllegalArgumentException("Not a valid image data URL.");
    }

    public Class b() {
        switch (this.f21045k) {
            case 1:
                return ByteBuffer.class;
            case 3:
                return InputStream.class;
            case 8:
                return ParcelFileDescriptor.class;
            default:
                return InputStream.class;
        }
    }

    @Override // X0.b
    public boolean e(Object obj, File file, X0.i iVar) {
        try {
            s1.b.d((ByteBuffer) obj, file);
            return true;
        } catch (IOException unused) {
            Log.isLoggable("ByteBufferEncoder", 3);
            return false;
        }
    }

    @Override // d1.t
    public s w(y yVar) {
        switch (this.f21045k) {
            case 0:
                return C1703C.f21046b;
            case 2:
                return new C1710d(0, new C1702B(1));
            case 4:
                return new C1710d(0, new C1702B(3));
            case 6:
                return new C1703C(1);
            case 11:
                return new C1701A(yVar.b(Uri.class, AssetFileDescriptor.class), 0);
            case 12:
                return new C1701A(yVar.b(Uri.class, ParcelFileDescriptor.class), 0);
            case 13:
                return new C1701A(yVar.b(Uri.class, InputStream.class), 0);
            default:
                return new C1706F(yVar.b(C1715i.class, InputStream.class));
        }
    }
}
