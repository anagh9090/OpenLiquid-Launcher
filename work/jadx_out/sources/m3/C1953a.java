package m3;

import android.graphics.RenderNode;
import java.lang.ref.WeakReference;

/* renamed from: m3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1953a {

    /* renamed from: a, reason: collision with root package name */
    public RenderNode f22700a;

    /* renamed from: b, reason: collision with root package name */
    public WeakReference f22701b;

    /* renamed from: c, reason: collision with root package name */
    public WeakReference f22702c;

    /* renamed from: d, reason: collision with root package name */
    public long f22703d = -1;
    public int e = -1;

    /* renamed from: f, reason: collision with root package name */
    public int f22704f = -1;
    public int g = -1;

    /* renamed from: h, reason: collision with root package name */
    public int f22705h = -1;

    /* renamed from: i, reason: collision with root package name */
    public float f22706i = Float.NaN;

    /* renamed from: j, reason: collision with root package name */
    public float f22707j = Float.NaN;

    /* renamed from: k, reason: collision with root package name */
    public int f22708k = Integer.MIN_VALUE;

    /* renamed from: l, reason: collision with root package name */
    public int f22709l = Integer.MIN_VALUE;

    /* renamed from: m, reason: collision with root package name */
    public float f22710m = -1.0f;

    /* renamed from: n, reason: collision with root package name */
    public boolean f22711n = false;

    public final void a() {
        RenderNode renderNode = this.f22700a;
        if (renderNode != null) {
            if (this.f22711n) {
                renderNode.setUseCompositingLayer(false, null);
                this.f22711n = false;
            }
            this.f22700a.setRenderEffect(null);
            this.f22700a.discardDisplayList();
            this.f22700a = null;
        }
        this.f22701b = null;
        this.f22702c = null;
        this.f22703d = -1L;
        this.e = -1;
        this.f22704f = -1;
        this.g = -1;
        this.f22705h = -1;
        this.f22706i = Float.NaN;
        this.f22707j = Float.NaN;
        this.f22708k = Integer.MIN_VALUE;
        this.f22709l = Integer.MIN_VALUE;
        this.f22710m = -1.0f;
    }
}
