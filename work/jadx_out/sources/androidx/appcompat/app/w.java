package androidx.appcompat.app;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class w implements View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final View f5000k;

    /* renamed from: l, reason: collision with root package name */
    public final String f5001l;

    /* renamed from: m, reason: collision with root package name */
    public Method f5002m;

    /* renamed from: n, reason: collision with root package name */
    public Context f5003n;

    public w(View view, String str) {
        this.f5000k = view;
        this.f5001l = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        Method method;
        if (this.f5002m == null) {
            View view2 = this.f5000k;
            Context context = view2.getContext();
            while (true) {
                String str2 = this.f5001l;
                if (context != null) {
                    try {
                        if (!context.isRestricted() && (method = context.getClass().getMethod(str2, View.class)) != null) {
                            this.f5002m = method;
                            this.f5003n = context;
                        }
                    } catch (NoSuchMethodException unused) {
                    }
                    if (context instanceof ContextWrapper) {
                        context = ((ContextWrapper) context).getBaseContext();
                    } else {
                        context = null;
                    }
                } else {
                    int id = view2.getId();
                    if (id == -1) {
                        str = "";
                    } else {
                        str = " with id '" + view2.getContext().getResources().getResourceEntryName(id) + "'";
                    }
                    StringBuilder p5 = AbstractC1854a.p("Could not find method ", str2, "(View) in a parent or ancestor Context for android:onClick attribute defined on view ");
                    p5.append(view2.getClass());
                    p5.append(str);
                    throw new IllegalStateException(p5.toString());
                }
            }
        }
        try {
            this.f5002m.invoke(this.f5003n, view);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("Could not execute non-public method for android:onClick", e);
        } catch (InvocationTargetException e4) {
            throw new IllegalStateException("Could not execute method for android:onClick", e4);
        }
    }
}
