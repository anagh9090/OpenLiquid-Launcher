package Z4;

import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class j extends R0.c {

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f4427m = 2;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f4428n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ p f4429o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(p pVar, Object[] objArr, int i6, ArrayList arrayList) {
        super("OkHttp %s Push Request[%s]", objArr);
        this.f4429o = pVar;
        this.f4428n = i6;
    }

    private final void d() {
        this.f4429o.f4458t.getClass();
        try {
            this.f4429o.f4446D.y(this.f4428n, 6);
            synchronized (this.f4429o) {
                this.f4429o.f4448F.remove(Integer.valueOf(this.f4428n));
            }
        } catch (IOException unused) {
        }
    }

    private final void e() {
        this.f4429o.f4458t.getClass();
        try {
            this.f4429o.f4446D.y(this.f4428n, 6);
            synchronized (this.f4429o) {
                this.f4429o.f4448F.remove(Integer.valueOf(this.f4428n));
            }
        } catch (IOException unused) {
        }
    }

    @Override // R0.c
    public final void b() {
        switch (this.f4427m) {
            case 0:
                d();
                return;
            case 1:
                e();
                return;
            default:
                this.f4429o.f4458t.getClass();
                synchronized (this.f4429o) {
                    this.f4429o.f4448F.remove(Integer.valueOf(this.f4428n));
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(p pVar, Object[] objArr, int i6, ArrayList arrayList, boolean z5) {
        super("OkHttp %s Push Headers[%s]", objArr);
        this.f4429o = pVar;
        this.f4428n = i6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(p pVar, Object[] objArr, int i6, int i7) {
        super("OkHttp %s Push Reset[%s]", objArr);
        this.f4429o = pVar;
        this.f4428n = i6;
    }
}
