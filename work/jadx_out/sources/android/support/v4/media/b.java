package android.support.v4.media;

import A1.p;
import android.content.ComponentName;
import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.os.Messenger;
import android.support.v4.media.session.MediaSessionCompat$Token;
import m2.h;
import r.C2039e;
import r.C2044j;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final Context f4726a;

    /* renamed from: b, reason: collision with root package name */
    public final MediaBrowser f4727b;

    /* renamed from: c, reason: collision with root package name */
    public final Bundle f4728c;

    /* renamed from: d, reason: collision with root package name */
    public final a f4729d = new a(this);
    public final C2039e e = new C2044j(0);

    /* renamed from: f, reason: collision with root package name */
    public h f4730f;
    public Messenger g;

    /* renamed from: h, reason: collision with root package name */
    public MediaSessionCompat$Token f4731h;

    /* JADX WARN: Type inference failed for: r0v1, types: [r.e, r.j] */
    public b(Context context, ComponentName componentName, p pVar) {
        this.f4726a = context;
        Bundle bundle = new Bundle();
        this.f4728c = bundle;
        bundle.putInt("extra_client_version", 1);
        pVar.f53l = this;
        this.f4727b = new MediaBrowser(context, componentName, (f) pVar.f52k, bundle);
    }
}
