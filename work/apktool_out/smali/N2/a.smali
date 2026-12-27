.class public final LN2/a;
.super Landroid/graphics/drawable/Drawable$ConstantState;
.source "SourceFile"


# instance fields
.field public a:LP2/g;

.field public b:Z


# direct methods
.method public constructor <init>(LN2/a;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable$ConstantState;-><init>()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, LN2/a;->a:LP2/g;

    .line 5
    .line 6
    iget-object v0, v0, LP2/g;->k:LP2/f;

    .line 7
    .line 8
    invoke-virtual {v0}, LP2/f;->newDrawable()Landroid/graphics/drawable/Drawable;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, LP2/g;

    .line 13
    .line 14
    iput-object v0, p0, LN2/a;->a:LP2/g;

    .line 15
    .line 16
    iget-boolean p1, p1, LN2/a;->b:Z

    .line 17
    .line 18
    iput-boolean p1, p0, LN2/a;->b:Z

    .line 19
    .line 20
    return-void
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
.method public final getChangingConfigurations()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
    .line 3
    .line 4
    .line 5
    .line 6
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
.end method

.method public final newDrawable()Landroid/graphics/drawable/Drawable;
    .locals 2

    .line 1
    new-instance v0, LN2/b;

    .line 2
    .line 3
    new-instance v1, LN2/a;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LN2/a;-><init>(LN2/a;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, LN2/b;-><init>(LN2/a;)V

    .line 9
    .line 10
    .line 11
    return-object v0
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
.end method
