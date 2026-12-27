package r0;

/* loaded from: classes.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public int f23639a;

    /* renamed from: b, reason: collision with root package name */
    public int f23640b;

    /* renamed from: c, reason: collision with root package name */
    public int f23641c;

    /* renamed from: d, reason: collision with root package name */
    public int f23642d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f23643f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f23644h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f23645i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f23646j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f23647k;

    /* renamed from: l, reason: collision with root package name */
    public int f23648l;

    /* renamed from: m, reason: collision with root package name */
    public long f23649m;

    /* renamed from: n, reason: collision with root package name */
    public int f23650n;

    public final void a(int i6) {
        if ((this.f23642d & i6) != 0) {
            return;
        }
        throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i6) + " but it is " + Integer.toBinaryString(this.f23642d));
    }

    public final int b() {
        if (this.g) {
            return this.f23640b - this.f23641c;
        }
        return this.e;
    }

    public final String toString() {
        return "State{mTargetPosition=" + this.f23639a + ", mData=null, mItemCount=" + this.e + ", mIsMeasuring=" + this.f23645i + ", mPreviousLayoutItemCount=" + this.f23640b + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f23641c + ", mStructureChanged=" + this.f23643f + ", mInPreLayout=" + this.g + ", mRunSimpleAnimations=" + this.f23646j + ", mRunPredictiveAnimations=" + this.f23647k + '}';
    }
}
