package com.luutinhit.launcher6;

import android.content.Intent;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.widget.Advanceable;
import com.luutinhit.launcher6.leftpage.widgets.AppSuggestionsWidget;
import com.luutinhit.launcherios.searchview.SearchViewLayout;
import java.util.Iterator;
import java.util.List;
import o4.CallableC1990a;
import o4.RunnableC1991b;
import t4.AbstractC2142f;
import w3.AbstractC2185g;

/* loaded from: classes.dex */
public final class A1 implements Handler.Callback {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f16478k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Launcher f16479l;

    public /* synthetic */ A1(Launcher launcher, int i6) {
        this.f16478k = i6;
        this.f16479l = launcher;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        Handler handler;
        Handler handler2;
        Intent intent;
        switch (this.f16478k) {
            case 0:
                int i6 = message.what;
                Launcher launcher = this.f16479l;
                int i7 = 0;
                if (i6 == 1) {
                    for (View view : launcher.mWidgetsToAdvance.keySet()) {
                        View findViewById = view.findViewById(launcher.mWidgetsToAdvance.get(view).autoAdvanceViewId);
                        int i8 = i7 * 250;
                        if (findViewById instanceof Advanceable) {
                            launcher.mHandler.postDelayed(new RunnableC1562d(6, findViewById), i8);
                        }
                        i7++;
                    }
                    launcher.sendAdvanceMessage(20000L);
                } else if (i6 == 2) {
                    launcher.mUserPresent = false;
                    launcher.mDragLayer.clearAllResizeFrames();
                    launcher.updateAutoAdvanceState();
                    if (launcher.isOpeningLeftPage()) {
                        launcher.moveWorkspaceToDefaultScreen();
                        launcher.showBlurWallpaperBackground(0.0f);
                    }
                    if (launcher.mLauncherCallbacks != null) {
                        launcher.mLauncherCallbacks.q();
                    }
                }
                return true;
            default:
                try {
                    int i9 = message.what;
                    Launcher launcher2 = this.f16479l;
                    if (i9 != 0) {
                        if (i9 != 1) {
                            if (i9 != 3) {
                                return true;
                            }
                            try {
                                BubbleTextView bubbleTextView = (BubbleTextView) message.obj;
                                if (bubbleTextView == null) {
                                    return true;
                                }
                                Object tag = bubbleTextView.getTag();
                                if (tag instanceof W2) {
                                    intent = ((W2) tag).f17428B;
                                } else if (tag instanceof C1558c) {
                                    intent = ((C1558c) tag).f17839B;
                                } else {
                                    intent = null;
                                }
                                if (intent == null || intent.getComponent() == null) {
                                    return true;
                                }
                                String flattenToString = intent.getComponent().flattenToString();
                                AbstractC2185g.e(launcher2.getApplicationContext(), flattenToString);
                                if (launcher2.mIconCache != null) {
                                    launcher2.mIconCache.V(flattenToString);
                                }
                                AppSuggestionsWidget.R0();
                                if (launcher2.mSearchView != null) {
                                    SearchViewLayout searchViewLayout = launcher2.mSearchView;
                                    searchViewLayout.getClass();
                                    try {
                                        new CallableC1990a(new B3.m(1, searchViewLayout, flattenToString)).T(AbstractC2142f.f24195b).R(new RunnableC1991b(new f5.h(11, searchViewLayout), g4.b.a(), 0));
                                        return true;
                                    } catch (NullPointerException e) {
                                        throw e;
                                    } catch (Throwable th) {
                                        com.bumptech.glide.d.h0(th);
                                        NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
                                        nullPointerException.initCause(th);
                                        throw nullPointerException;
                                    }
                                }
                                return true;
                            } catch (Throwable th2) {
                                th2.getMessage();
                                return true;
                            }
                        }
                        launcher2.clearBadgeCount();
                        Iterator it = ((List) message.obj).iterator();
                        while (it.hasNext()) {
                            Launcher.M(launcher2, (String) it.next());
                        }
                        handler2 = launcher2.mUiHandler;
                        handler2.obtainMessage(message.what).sendToTarget();
                        return true;
                    }
                    launcher2.clearBadgeCount();
                    handler = launcher2.mUiHandler;
                    handler.obtainMessage(message.what).sendToTarget();
                    return true;
                } catch (Throwable th3) {
                    th3.getMessage();
                    return false;
                }
        }
    }
}
