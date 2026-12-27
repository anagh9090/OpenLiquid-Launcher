package M3;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final ContentResolver f2126a;

    /* renamed from: c, reason: collision with root package name */
    public final Handler f2128c;

    /* renamed from: d, reason: collision with root package name */
    public final a f2129d;
    public L3.a e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f2130f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f2131h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f2132i;

    /* renamed from: j, reason: collision with root package name */
    public long f2133j;

    /* renamed from: k, reason: collision with root package name */
    public final A3.h f2134k = new A3.h(11, this);

    /* renamed from: b, reason: collision with root package name */
    public final ExecutorService f2127b = Executors.newSingleThreadExecutor();

    public c(Context context) {
        this.f2126a = context.getApplicationContext().getContentResolver();
        Handler handler = new Handler(Looper.getMainLooper());
        this.f2128c = handler;
        this.f2129d = new a(this, handler, 0);
    }
}
