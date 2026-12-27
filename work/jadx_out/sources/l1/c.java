package l1;

import X0.i;
import Z0.z;
import Z4.x;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;
import k1.C1857b;
import k1.C1861f;

/* loaded from: classes.dex */
public final class c implements a {

    /* renamed from: l, reason: collision with root package name */
    public static final c f22271l = new c(0);

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f22272k;

    public /* synthetic */ c(int i6) {
        this.f22272k = i6;
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [byte[], java.io.Serializable] */
    @Override // l1.a
    public final z e(z zVar, i iVar) {
        x xVar;
        byte[] bArr;
        switch (this.f22272k) {
            case 0:
                return zVar;
            default:
                ByteBuffer asReadOnlyBuffer = ((C1861f) ((C1857b) zVar.get()).f21962k.f671b).f21977a.f3800d.asReadOnlyBuffer();
                AtomicReference atomicReference = s1.b.f23977a;
                if (!asReadOnlyBuffer.isReadOnly() && asReadOnlyBuffer.hasArray()) {
                    xVar = new x(asReadOnlyBuffer.array(), asReadOnlyBuffer.arrayOffset(), asReadOnlyBuffer.limit());
                } else {
                    xVar = null;
                }
                if (xVar != null && xVar.f4509a == 0) {
                    if (xVar.f4510b == ((byte[]) xVar.f4511c).length) {
                        bArr = asReadOnlyBuffer.array();
                        return new g1.z(bArr);
                    }
                }
                ByteBuffer asReadOnlyBuffer2 = asReadOnlyBuffer.asReadOnlyBuffer();
                byte[] bArr2 = new byte[asReadOnlyBuffer2.limit()];
                asReadOnlyBuffer2.get(bArr2);
                bArr = bArr2;
                return new g1.z(bArr);
        }
    }
}
