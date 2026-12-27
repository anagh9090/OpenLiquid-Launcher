package androidx.emoji2.text;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import d1.C1709c;
import d1.InterfaceC1713g;
import d1.t;
import d1.y;
import java.io.InputStream;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class j implements g, t, InterfaceC1713g {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f5968k;

    /* renamed from: l, reason: collision with root package name */
    public final Context f5969l;

    public /* synthetic */ j(Context context, int i6) {
        this.f5968k = i6;
        this.f5969l = context;
    }

    @Override // d1.InterfaceC1713g
    public Class a() {
        return Drawable.class;
    }

    @Override // androidx.emoji2.text.g
    public void b(e2.e eVar) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new a("EmojiCompatInitializer"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new D3.n(this, eVar, threadPoolExecutor, 1));
    }

    @Override // d1.InterfaceC1713g
    public Object c(int i6, Resources.Theme theme, Resources resources) {
        Context context = this.f5969l;
        return android.support.v4.media.session.i.n(context, context, i6, theme);
    }

    @Override // d1.InterfaceC1713g
    public /* bridge */ /* synthetic */ void d(Object obj) {
    }

    @Override // d1.t
    public d1.s w(y yVar) {
        switch (this.f5968k) {
            case 1:
                return new C1709c(this.f5969l, this);
            default:
                return new C1709c(this.f5969l, yVar.b(Integer.class, InputStream.class));
        }
    }

    public j(Context context) {
        this.f5968k = 0;
        this.f5969l = context.getApplicationContext();
    }
}
