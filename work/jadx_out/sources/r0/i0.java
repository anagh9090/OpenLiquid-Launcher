package r0;

import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class i0 {

    /* renamed from: a, reason: collision with root package name */
    public int f23754a;

    /* renamed from: b, reason: collision with root package name */
    public int f23755b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f23756c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f23757d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public int[] f23758f;
    public final /* synthetic */ StaggeredGridLayoutManager g;

    public i0(StaggeredGridLayoutManager staggeredGridLayoutManager) {
        this.g = staggeredGridLayoutManager;
        a();
    }

    public final void a() {
        this.f23754a = -1;
        this.f23755b = Integer.MIN_VALUE;
        this.f23756c = false;
        this.f23757d = false;
        this.e = false;
        int[] iArr = this.f23758f;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
    }
}
