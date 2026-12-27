package P4;

import android.os.Parcel;

/* renamed from: P4.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0104l extends RuntimeException {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2638k;

    @Override // java.lang.Throwable
    public String getMessage() {
        switch (this.f2638k) {
            case 11:
                return "Chain of Causes for CompositeException In Order Received =>";
            default:
                return super.getMessage();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0104l(int i6, String str, Throwable th) {
        super(str, th);
        this.f2638k = i6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0104l(int i6, Throwable th) {
        super(th);
        this.f2638k = i6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0104l(String str, int i6) {
        super(str);
        this.f2638k = i6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0104l(String str, Parcel parcel) {
        super(str + " Parcel: pos=" + parcel.dataPosition() + " size=" + parcel.dataSize());
        this.f2638k = 1;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0104l(h5.M m5) {
        super(r0.toString());
        this.f2638k = 10;
        StringBuilder sb = new StringBuilder("HTTP ");
        T4.G g = m5.f21756a;
        sb.append(g.f3339m);
        sb.append(" ");
        sb.append(g.f3340n);
    }
}
