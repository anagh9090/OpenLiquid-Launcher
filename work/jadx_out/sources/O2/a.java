package O2;

import android.graphics.Paint;
import android.graphics.Path;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: i, reason: collision with root package name */
    public static final int[] f2300i = new int[3];

    /* renamed from: j, reason: collision with root package name */
    public static final float[] f2301j = {0.0f, 0.5f, 1.0f};

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f2302k = new int[4];

    /* renamed from: l, reason: collision with root package name */
    public static final float[] f2303l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* renamed from: a, reason: collision with root package name */
    public final Paint f2304a;

    /* renamed from: b, reason: collision with root package name */
    public final Paint f2305b;

    /* renamed from: c, reason: collision with root package name */
    public final Paint f2306c;

    /* renamed from: d, reason: collision with root package name */
    public int f2307d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f2308f;
    public final Path g = new Path();

    /* renamed from: h, reason: collision with root package name */
    public final Paint f2309h;

    public a() {
        Paint paint = new Paint();
        this.f2309h = paint;
        this.f2304a = new Paint();
        this.f2307d = H.a.i(-16777216, 68);
        this.e = H.a.i(-16777216, 20);
        this.f2308f = H.a.i(-16777216, 0);
        this.f2304a.setColor(this.f2307d);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f2305b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f2306c = new Paint(paint2);
    }
}
