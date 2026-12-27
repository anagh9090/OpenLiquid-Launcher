.class public final Landroidx/fragment/app/t;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/LayoutInflater$Factory2;


# instance fields
.field public final k:Landroidx/fragment/app/B;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/B;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/fragment/app/t;->k:Landroidx/fragment/app/B;

    .line 5
    .line 6
    return-void
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method


# virtual methods
.method public final onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;
    .locals 10

    .line 2
    const-class v0, Landroidx/fragment/app/FragmentContainerView;

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x1

    iget-object v4, p0, Landroidx/fragment/app/t;->k:Landroidx/fragment/app/B;

    if-eqz v0, :cond_b

    .line 3
    new-instance p1, Landroidx/fragment/app/FragmentContainerView;

    .line 4
    invoke-direct {p1, p3, p4}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 5
    iput-boolean v3, p1, Landroidx/fragment/app/FragmentContainerView;->n:Z

    .line 6
    invoke-interface {p4}, Landroid/util/AttributeSet;->getClassAttribute()Ljava/lang/String;

    move-result-object p2

    .line 7
    sget-object v0, Lb0/a;->b:[I

    invoke-virtual {p3, p4, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p4

    if-nez p2, :cond_0

    .line 8
    invoke-virtual {p4, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p2

    .line 9
    :cond_0
    invoke-virtual {p4, v3}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 10
    invoke-virtual {p4}, Landroid/content/res/TypedArray;->recycle()V

    .line 11
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p4

    .line 12
    invoke-virtual {v4, p4}, Landroidx/fragment/app/B;->v(I)Landroidx/fragment/app/o;

    move-result-object v5

    if-eqz p2, :cond_8

    if-nez v5, :cond_8

    if-gtz p4, :cond_2

    if-eqz v0, :cond_1

    .line 13
    const-string p1, " with tag "

    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    .line 14
    :cond_1
    const-string p1, ""

    .line 15
    :goto_0
    new-instance p3, Ljava/lang/IllegalStateException;

    const-string p4, "FragmentContainerView must have an android:id to add Fragment "

    .line 16
    invoke-static {p4, p2, p1}, Lk0/a;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 17
    invoke-direct {p3, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p3

    .line 18
    :cond_2
    invoke-virtual {v4}, Landroidx/fragment/app/B;->y()Landroidx/fragment/app/v;

    move-result-object p4

    invoke-virtual {p3}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    invoke-virtual {p4, p2}, Landroidx/fragment/app/v;->a(Ljava/lang/String;)Landroidx/fragment/app/o;

    move-result-object p2

    .line 19
    iput-boolean v3, p2, Landroidx/fragment/app/o;->N:Z

    .line 20
    iget-object p3, p2, Landroidx/fragment/app/o;->D:Landroidx/fragment/app/p;

    if-nez p3, :cond_3

    move-object p3, v2

    goto :goto_1

    :cond_3
    iget-object p3, p3, Landroidx/fragment/app/p;->k:Landroidx/fragment/app/FragmentActivity;

    :goto_1
    if-eqz p3, :cond_4

    .line 21
    iput-boolean v3, p2, Landroidx/fragment/app/o;->N:Z

    .line 22
    :cond_4
    new-instance p3, Landroidx/fragment/app/a;

    invoke-direct {p3, v4}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/B;)V

    .line 23
    iput-boolean v3, p3, Landroidx/fragment/app/a;->o:Z

    .line 24
    iput-object p1, p2, Landroidx/fragment/app/o;->O:Landroid/view/ViewGroup;

    .line 25
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p4

    .line 26
    invoke-virtual {p3, p4, p2, v0, v3}, Landroidx/fragment/app/a;->e(ILandroidx/fragment/app/o;Ljava/lang/String;I)V

    .line 27
    iget-boolean p2, p3, Landroidx/fragment/app/a;->g:Z

    if-nez p2, :cond_7

    .line 28
    iget-object p2, p3, Landroidx/fragment/app/a;->p:Landroidx/fragment/app/B;

    iget-object p4, p2, Landroidx/fragment/app/B;->n:Landroidx/fragment/app/p;

    if-eqz p4, :cond_8

    .line 29
    iget-boolean p4, p2, Landroidx/fragment/app/B;->A:Z

    if-eqz p4, :cond_5

    goto :goto_2

    .line 30
    :cond_5
    invoke-virtual {p2, v3}, Landroidx/fragment/app/B;->s(Z)V

    .line 31
    iget-object p4, p2, Landroidx/fragment/app/B;->C:Ljava/util/ArrayList;

    iget-object v0, p2, Landroidx/fragment/app/B;->D:Ljava/util/ArrayList;

    invoke-virtual {p3, p4, v0}, Landroidx/fragment/app/a;->a(Ljava/util/ArrayList;Ljava/util/ArrayList;)Z

    .line 32
    iput-boolean v3, p2, Landroidx/fragment/app/B;->b:Z

    .line 33
    :try_start_0
    iget-object p3, p2, Landroidx/fragment/app/B;->C:Ljava/util/ArrayList;

    iget-object p4, p2, Landroidx/fragment/app/B;->D:Ljava/util/ArrayList;

    invoke-virtual {p2, p3, p4}, Landroidx/fragment/app/B;->J(Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    invoke-virtual {p2}, Landroidx/fragment/app/B;->d()V

    .line 35
    invoke-virtual {p2}, Landroidx/fragment/app/B;->S()V

    .line 36
    iget-boolean p3, p2, Landroidx/fragment/app/B;->B:Z

    if-eqz p3, :cond_6

    .line 37
    iput-boolean v1, p2, Landroidx/fragment/app/B;->B:Z

    .line 38
    invoke-virtual {p2}, Landroidx/fragment/app/B;->R()V

    .line 39
    :cond_6
    iget-object p2, p2, Landroidx/fragment/app/B;->c:Lg2/e;

    iget-object p2, p2, Lg2/e;->m:Ljava/lang/Object;

    check-cast p2, Ljava/util/HashMap;

    invoke-virtual {p2}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object p2

    .line 40
    invoke-static {v2}, Ljava/util/Collections;->singleton(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object p3

    invoke-interface {p2, p3}, Ljava/util/Collection;->removeAll(Ljava/util/Collection;)Z

    goto :goto_2

    :catchall_0
    move-exception p1

    .line 41
    invoke-virtual {p2}, Landroidx/fragment/app/B;->d()V

    .line 42
    throw p1

    .line 43
    :cond_7
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "This transaction is already being added to the back stack"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 44
    :cond_8
    :goto_2
    iget-object p2, v4, Landroidx/fragment/app/B;->c:Lg2/e;

    invoke-virtual {p2}, Lg2/e;->r()Ljava/util/ArrayList;

    move-result-object p2

    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result p3

    :cond_9
    :goto_3
    if-ge v1, p3, :cond_a

    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p4

    add-int/lit8 v1, v1, 0x1

    check-cast p4, Landroidx/fragment/app/H;

    .line 45
    iget-object v0, p4, Landroidx/fragment/app/H;->c:Landroidx/fragment/app/o;

    .line 46
    iget v2, v0, Landroidx/fragment/app/o;->H:I

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result v3

    if-ne v2, v3, :cond_9

    iget-object v2, v0, Landroidx/fragment/app/o;->P:Landroid/view/View;

    if-eqz v2, :cond_9

    .line 47
    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    if-nez v2, :cond_9

    .line 48
    iput-object p1, v0, Landroidx/fragment/app/o;->O:Landroid/view/ViewGroup;

    .line 49
    invoke-virtual {p4}, Landroidx/fragment/app/H;->b()V

    goto :goto_3

    :cond_a
    return-object p1

    .line 50
    :cond_b
    const-string v0, "fragment"

    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_c

    goto/16 :goto_b

    .line 51
    :cond_c
    const-string p2, "class"

    invoke-interface {p4, v2, p2}, Landroid/util/AttributeSet;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    .line 52
    sget-object v0, Lb0/a;->a:[I

    invoke-virtual {p3, p4, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object v0

    if-nez p2, :cond_d

    .line 53
    invoke-virtual {v0, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p2

    :cond_d
    const/4 v5, -0x1

    .line 54
    invoke-virtual {v0, v3, v5}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v6

    const/4 v7, 0x2

    .line 55
    invoke-virtual {v0, v7}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v8

    .line 56
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    if-eqz p2, :cond_20

    .line 57
    invoke-virtual {p3}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    .line 58
    :try_start_1
    invoke-static {v0, p2}, Landroidx/fragment/app/v;->b(Ljava/lang/ClassLoader;Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 59
    const-class v9, Landroidx/fragment/app/o;

    invoke-virtual {v9, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0
    :try_end_1
    .catch Ljava/lang/ClassNotFoundException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_4

    :catch_0
    nop

    const/4 v0, 0x0

    :goto_4
    if-nez v0, :cond_e

    goto/16 :goto_b

    :cond_e
    if-eqz p1, :cond_f

    .line 60
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result v1

    :cond_f
    if-ne v1, v5, :cond_11

    if-ne v6, v5, :cond_11

    if-eqz v8, :cond_10

    goto :goto_5

    .line 61
    :cond_10
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {p4}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p4, ": Must specify unique android:id, android:tag, or have a parent with an id for "

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_11
    :goto_5
    if-eq v6, v5, :cond_12

    .line 62
    invoke-virtual {v4, v6}, Landroidx/fragment/app/B;->v(I)Landroidx/fragment/app/o;

    move-result-object v0

    goto :goto_6

    :cond_12
    move-object v0, v2

    :goto_6
    if-nez v0, :cond_13

    if-eqz v8, :cond_13

    .line 63
    invoke-virtual {v4, v8}, Landroidx/fragment/app/B;->w(Ljava/lang/String;)Landroidx/fragment/app/o;

    move-result-object v0

    :cond_13
    if-nez v0, :cond_14

    if-eq v1, v5, :cond_14

    .line 64
    invoke-virtual {v4, v1}, Landroidx/fragment/app/B;->v(I)Landroidx/fragment/app/o;

    move-result-object v0

    :cond_14
    if-nez v0, :cond_18

    .line 65
    invoke-virtual {v4}, Landroidx/fragment/app/B;->y()Landroidx/fragment/app/v;

    move-result-object p4

    .line 66
    invoke-virtual {p3}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 67
    invoke-virtual {p4, p2}, Landroidx/fragment/app/v;->a(Ljava/lang/String;)Landroidx/fragment/app/o;

    move-result-object v0

    .line 68
    iput-boolean v3, v0, Landroidx/fragment/app/o;->x:Z

    if-eqz v6, :cond_15

    move p3, v6

    goto :goto_7

    :cond_15
    move p3, v1

    .line 69
    :goto_7
    iput p3, v0, Landroidx/fragment/app/o;->G:I

    .line 70
    iput v1, v0, Landroidx/fragment/app/o;->H:I

    .line 71
    iput-object v8, v0, Landroidx/fragment/app/o;->I:Ljava/lang/String;

    .line 72
    iput-boolean v3, v0, Landroidx/fragment/app/o;->y:Z

    .line 73
    iput-object v4, v0, Landroidx/fragment/app/o;->C:Landroidx/fragment/app/B;

    .line 74
    iget-object p3, v4, Landroidx/fragment/app/B;->n:Landroidx/fragment/app/p;

    .line 75
    iput-object p3, v0, Landroidx/fragment/app/o;->D:Landroidx/fragment/app/p;

    .line 76
    iget-object p4, p3, Landroidx/fragment/app/p;->l:Landroidx/fragment/app/FragmentActivity;

    .line 77
    iput-boolean v3, v0, Landroidx/fragment/app/o;->N:Z

    if-nez p3, :cond_16

    goto :goto_8

    .line 78
    :cond_16
    iget-object v2, p3, Landroidx/fragment/app/p;->k:Landroidx/fragment/app/FragmentActivity;

    :goto_8
    if-eqz v2, :cond_17

    .line 79
    iput-boolean v3, v0, Landroidx/fragment/app/o;->N:Z

    .line 80
    :cond_17
    invoke-virtual {v4, v0}, Landroidx/fragment/app/B;->a(Landroidx/fragment/app/o;)Landroidx/fragment/app/H;

    move-result-object p3

    .line 81
    invoke-static {v7}, Landroidx/fragment/app/B;->A(I)Z

    move-result p4

    if-eqz p4, :cond_1b

    .line 82
    invoke-virtual {v0}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 83
    invoke-static {v6}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    goto :goto_a

    .line 84
    :cond_18
    iget-boolean p3, v0, Landroidx/fragment/app/o;->y:Z

    if-nez p3, :cond_1f

    .line 85
    iput-boolean v3, v0, Landroidx/fragment/app/o;->y:Z

    .line 86
    iput-object v4, v0, Landroidx/fragment/app/o;->C:Landroidx/fragment/app/B;

    .line 87
    iget-object p3, v4, Landroidx/fragment/app/B;->n:Landroidx/fragment/app/p;

    .line 88
    iput-object p3, v0, Landroidx/fragment/app/o;->D:Landroidx/fragment/app/p;

    .line 89
    iget-object p4, p3, Landroidx/fragment/app/p;->l:Landroidx/fragment/app/FragmentActivity;

    .line 90
    iput-boolean v3, v0, Landroidx/fragment/app/o;->N:Z

    if-nez p3, :cond_19

    goto :goto_9

    .line 91
    :cond_19
    iget-object v2, p3, Landroidx/fragment/app/p;->k:Landroidx/fragment/app/FragmentActivity;

    :goto_9
    if-eqz v2, :cond_1a

    .line 92
    iput-boolean v3, v0, Landroidx/fragment/app/o;->N:Z

    .line 93
    :cond_1a
    invoke-virtual {v4, v0}, Landroidx/fragment/app/B;->f(Landroidx/fragment/app/o;)Landroidx/fragment/app/H;

    move-result-object p3

    .line 94
    invoke-static {v7}, Landroidx/fragment/app/B;->A(I)Z

    move-result p4

    if-eqz p4, :cond_1b

    .line 95
    invoke-virtual {v0}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 96
    invoke-static {v6}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 97
    :cond_1b
    :goto_a
    check-cast p1, Landroid/view/ViewGroup;

    iput-object p1, v0, Landroidx/fragment/app/o;->O:Landroid/view/ViewGroup;

    .line 98
    invoke-virtual {p3}, Landroidx/fragment/app/H;->k()V

    .line 99
    invoke-virtual {p3}, Landroidx/fragment/app/H;->j()V

    .line 100
    iget-object p1, v0, Landroidx/fragment/app/o;->P:Landroid/view/View;

    if-eqz p1, :cond_1e

    if-eqz v6, :cond_1c

    .line 101
    invoke-virtual {p1, v6}, Landroid/view/View;->setId(I)V

    .line 102
    :cond_1c
    iget-object p1, v0, Landroidx/fragment/app/o;->P:Landroid/view/View;

    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_1d

    .line 103
    iget-object p1, v0, Landroidx/fragment/app/o;->P:Landroid/view/View;

    invoke-virtual {p1, v8}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 104
    :cond_1d
    iget-object p1, v0, Landroidx/fragment/app/o;->P:Landroid/view/View;

    new-instance p2, Landroidx/fragment/app/s;

    invoke-direct {p2, p0, p3}, Landroidx/fragment/app/s;-><init>(Landroidx/fragment/app/t;Landroidx/fragment/app/H;)V

    invoke-virtual {p1, p2}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 105
    iget-object p1, v0, Landroidx/fragment/app/o;->P:Landroid/view/View;

    return-object p1

    .line 106
    :cond_1e
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p3, "Fragment "

    const-string p4, " did not create a view."

    .line 107
    invoke-static {p3, p2, p4}, Lk0/a;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    .line 108
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 109
    :cond_1f
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {p4}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p4, ": Duplicate id 0x"

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    invoke-static {v6}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p4, ", tag "

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p4, ", or parent id 0x"

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p4, " with another fragment for "

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_20
    :goto_b
    return-object v2
.end method

.method public final onCreateView(Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, v0, p1, p2, p3}, Landroidx/fragment/app/t;->onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method
