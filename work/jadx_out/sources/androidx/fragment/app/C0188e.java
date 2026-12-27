package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.google.android.renderscript.R;

/* renamed from: androidx.fragment.app.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0188e extends AbstractC0189f {

    /* renamed from: m, reason: collision with root package name */
    public boolean f6132m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f6133n;

    /* renamed from: o, reason: collision with root package name */
    public g2.g f6134o;

    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0063 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final g2.g l(Context context) {
        boolean z5;
        int i6;
        int i7;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        Animation loadAnimation;
        g2.g gVar;
        if (this.f6133n) {
            return this.f6134o;
        }
        M m5 = (M) this.f6135k;
        if (m5.f6088a == 2) {
            z5 = true;
        } else {
            z5 = false;
        }
        boolean z6 = this.f6132m;
        o oVar = m5.f6090c;
        C0197n c0197n = oVar.f6188S;
        if (c0197n == null) {
            i6 = 0;
        } else {
            i6 = c0197n.f6164f;
        }
        if (z6) {
            if (z5) {
                if (c0197n != null) {
                    i7 = c0197n.f6163d;
                    oVar.Q(0, 0, 0, 0);
                    viewGroup = oVar.f6184O;
                    g2.g gVar2 = null;
                    if (viewGroup != null && viewGroup.getTag(R.id.visible_removing_fragment_view_tag) != null) {
                        oVar.f6184O.setTag(R.id.visible_removing_fragment_view_tag, null);
                    }
                    viewGroup2 = oVar.f6184O;
                    if (viewGroup2 != null || viewGroup2.getLayoutTransition() == null) {
                        if (i7 == 0 && i6 != 0) {
                            if (i6 == 4097) {
                                if (i6 != 4099) {
                                    if (i6 != 8194) {
                                        i7 = -1;
                                    } else if (z5) {
                                        i7 = R.animator.fragment_close_enter;
                                    } else {
                                        i7 = R.animator.fragment_close_exit;
                                    }
                                } else if (z5) {
                                    i7 = R.animator.fragment_fade_enter;
                                } else {
                                    i7 = R.animator.fragment_fade_exit;
                                }
                            } else if (z5) {
                                i7 = R.animator.fragment_open_enter;
                            } else {
                                i7 = R.animator.fragment_open_exit;
                            }
                        }
                        if (i7 != 0) {
                            boolean equals = "anim".equals(context.getResources().getResourceTypeName(i7));
                            try {
                                if (equals) {
                                    try {
                                        loadAnimation = AnimationUtils.loadAnimation(context, i7);
                                    } catch (Resources.NotFoundException e) {
                                        throw e;
                                    } catch (RuntimeException unused) {
                                    }
                                    if (loadAnimation != null) {
                                        gVar = new g2.g(loadAnimation);
                                        gVar2 = gVar;
                                    }
                                }
                                Animator loadAnimator = AnimatorInflater.loadAnimator(context, i7);
                                if (loadAnimator != null) {
                                    gVar = new g2.g(loadAnimator);
                                    gVar2 = gVar;
                                }
                            } catch (RuntimeException e4) {
                                if (!equals) {
                                    Animation loadAnimation2 = AnimationUtils.loadAnimation(context, i7);
                                    if (loadAnimation2 != null) {
                                        gVar2 = new g2.g(loadAnimation2);
                                    }
                                } else {
                                    throw e4;
                                }
                            }
                        }
                    }
                    this.f6134o = gVar2;
                    this.f6133n = true;
                    return gVar2;
                }
                i7 = 0;
                oVar.Q(0, 0, 0, 0);
                viewGroup = oVar.f6184O;
                g2.g gVar22 = null;
                if (viewGroup != null) {
                    oVar.f6184O.setTag(R.id.visible_removing_fragment_view_tag, null);
                }
                viewGroup2 = oVar.f6184O;
                if (viewGroup2 != null) {
                }
                if (i7 == 0) {
                    if (i6 == 4097) {
                    }
                }
                if (i7 != 0) {
                }
                this.f6134o = gVar22;
                this.f6133n = true;
                return gVar22;
            }
            if (c0197n != null) {
                i7 = c0197n.e;
                oVar.Q(0, 0, 0, 0);
                viewGroup = oVar.f6184O;
                g2.g gVar222 = null;
                if (viewGroup != null) {
                }
                viewGroup2 = oVar.f6184O;
                if (viewGroup2 != null) {
                }
                if (i7 == 0) {
                }
                if (i7 != 0) {
                }
                this.f6134o = gVar222;
                this.f6133n = true;
                return gVar222;
            }
            i7 = 0;
            oVar.Q(0, 0, 0, 0);
            viewGroup = oVar.f6184O;
            g2.g gVar2222 = null;
            if (viewGroup != null) {
            }
            viewGroup2 = oVar.f6184O;
            if (viewGroup2 != null) {
            }
            if (i7 == 0) {
            }
            if (i7 != 0) {
            }
            this.f6134o = gVar2222;
            this.f6133n = true;
            return gVar2222;
        }
        if (z5) {
            if (c0197n != null) {
                i7 = c0197n.f6161b;
                oVar.Q(0, 0, 0, 0);
                viewGroup = oVar.f6184O;
                g2.g gVar22222 = null;
                if (viewGroup != null) {
                }
                viewGroup2 = oVar.f6184O;
                if (viewGroup2 != null) {
                }
                if (i7 == 0) {
                }
                if (i7 != 0) {
                }
                this.f6134o = gVar22222;
                this.f6133n = true;
                return gVar22222;
            }
            i7 = 0;
            oVar.Q(0, 0, 0, 0);
            viewGroup = oVar.f6184O;
            g2.g gVar222222 = null;
            if (viewGroup != null) {
            }
            viewGroup2 = oVar.f6184O;
            if (viewGroup2 != null) {
            }
            if (i7 == 0) {
            }
            if (i7 != 0) {
            }
            this.f6134o = gVar222222;
            this.f6133n = true;
            return gVar222222;
        }
        if (c0197n != null) {
            i7 = c0197n.f6162c;
            oVar.Q(0, 0, 0, 0);
            viewGroup = oVar.f6184O;
            g2.g gVar2222222 = null;
            if (viewGroup != null) {
            }
            viewGroup2 = oVar.f6184O;
            if (viewGroup2 != null) {
            }
            if (i7 == 0) {
            }
            if (i7 != 0) {
            }
            this.f6134o = gVar2222222;
            this.f6133n = true;
            return gVar2222222;
        }
        i7 = 0;
        oVar.Q(0, 0, 0, 0);
        viewGroup = oVar.f6184O;
        g2.g gVar22222222 = null;
        if (viewGroup != null) {
        }
        viewGroup2 = oVar.f6184O;
        if (viewGroup2 != null) {
        }
        if (i7 == 0) {
        }
        if (i7 != 0) {
        }
        this.f6134o = gVar22222222;
        this.f6133n = true;
        return gVar22222222;
    }
}
