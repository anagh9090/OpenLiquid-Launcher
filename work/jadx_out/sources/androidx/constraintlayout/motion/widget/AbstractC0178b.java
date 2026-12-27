package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.AttributeSet;
import java.util.HashMap;
import java.util.HashSet;

/* renamed from: androidx.constraintlayout.motion.widget.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0178b {

    /* renamed from: a, reason: collision with root package name */
    public int f5418a = -1;

    /* renamed from: b, reason: collision with root package name */
    public int f5419b = -1;

    /* renamed from: c, reason: collision with root package name */
    public String f5420c = null;

    /* renamed from: d, reason: collision with root package name */
    public HashMap f5421d;

    public abstract void a(HashMap hashMap);

    public abstract AbstractC0178b b();

    public AbstractC0178b c(AbstractC0178b abstractC0178b) {
        this.f5418a = abstractC0178b.f5418a;
        this.f5419b = abstractC0178b.f5419b;
        this.f5420c = abstractC0178b.f5420c;
        this.f5421d = abstractC0178b.f5421d;
        return this;
    }

    public abstract void d(HashSet hashSet);

    public abstract void e(Context context, AttributeSet attributeSet);

    public void f(HashMap hashMap) {
    }
}
