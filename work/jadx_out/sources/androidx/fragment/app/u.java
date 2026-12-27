package androidx.fragment.app;

import androidx.appcompat.app.AppCompatActivity;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public boolean f6226a;

    /* renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f6227b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f6228c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f6229d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u(AppCompatActivity appCompatActivity, int i6) {
        this(true);
        this.f6228c = i6;
        this.f6229d = appCompatActivity;
    }

    public u(boolean z5) {
        this.f6227b = new CopyOnWriteArrayList();
        this.f6226a = z5;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public u(B b2) {
        this(false);
        this.f6228c = 0;
        this.f6229d = b2;
    }
}
