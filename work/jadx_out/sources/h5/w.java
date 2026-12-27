package h5;

import java.lang.reflect.Array;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class w extends U {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21811b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ U f21812c;

    public /* synthetic */ w(U u4, int i6) {
        this.f21811b = i6;
        this.f21812c = u4;
    }

    @Override // h5.U
    public final void a(J j6, Object obj) {
        switch (this.f21811b) {
            case 0:
                Iterable iterable = (Iterable) obj;
                if (iterable != null) {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        this.f21812c.a(j6, it.next());
                    }
                    return;
                }
                return;
            default:
                if (obj != null) {
                    int length = Array.getLength(obj);
                    for (int i6 = 0; i6 < length; i6++) {
                        this.f21812c.a(j6, Array.get(obj, i6));
                    }
                    return;
                }
                return;
        }
    }
}
