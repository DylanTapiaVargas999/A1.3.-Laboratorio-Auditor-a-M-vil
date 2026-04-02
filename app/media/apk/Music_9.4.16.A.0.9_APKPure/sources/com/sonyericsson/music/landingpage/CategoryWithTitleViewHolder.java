package com.sonyericsson.music.landingpage;

import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.sonyericsson.music.R;
import com.sonyericsson.music.landingpage.LandingPageCategoryAdapter;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
class CategoryWithTitleViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
    private static final int ANIM_DURATION_HEADER_COLOR = 500;
    private ObjectAnimator mAnimator;
    private final TextView mCategoryButton;
    private final TextView mCategoryTitle;
    private final RelativeLayout mCategoryTitleWrap;
    private WeakReference<LandingPageCategoryAdapter.CategoryClickListener> mCategoryWrapClickListenerRef;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CategoryWithTitleViewHolder(View view) {
        super(view);
        this.mCategoryTitleWrap = (RelativeLayout) view.findViewById(R.id.category_title_wrap);
        this.mCategoryTitle = (TextView) view.findViewById(R.id.category_title);
        this.mCategoryButton = (TextView) view.findViewById(R.id.open_button);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void enableCategoryButton(LandingPageCategoryAdapter.CategoryClickListener categoryClickListener) {
        TextView textView = this.mCategoryButton;
        if (textView == null || this.mCategoryTitleWrap == null) {
            return;
        }
        textView.setVisibility(0);
        WeakReference<LandingPageCategoryAdapter.CategoryClickListener> weakReference = this.mCategoryWrapClickListenerRef;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.mCategoryWrapClickListenerRef = new WeakReference<>(categoryClickListener);
        this.mCategoryTitleWrap.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        LandingPageCategoryAdapter.CategoryClickListener categoryClickListener;
        WeakReference<LandingPageCategoryAdapter.CategoryClickListener> weakReference = this.mCategoryWrapClickListenerRef;
        if (weakReference == null || (categoryClickListener = weakReference.get()) == null) {
            return;
        }
        categoryClickListener.onCategoryButtonClick();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void removeCategoryButtonListener() {
        if (this.mCategoryTitleWrap != null) {
            WeakReference<LandingPageCategoryAdapter.CategoryClickListener> weakReference = this.mCategoryWrapClickListenerRef;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.mCategoryWrapClickListenerRef = null;
            this.mCategoryTitleWrap.setOnClickListener(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void resetTitleColorAnimation() {
        ObjectAnimator objectAnimator = this.mAnimator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.mAnimator = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setCategoryTitle(String str) {
        TextView textView = this.mCategoryTitle;
        if (textView != null) {
            textView.setText(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setCategoryTitleColor(Context context, boolean z, boolean z2) {
        setCategoryTitleColor(context, z, z2, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setCategoryTitleColor(Context context, boolean z, boolean z2, boolean z3) {
        if (this.mCategoryTitle != null) {
            int color = ContextCompat.getColor(context, z ? R.color.landing_page_category_name_text_color_dark : R.color.landing_page_category_name_text_color_light);
            resetTitleColorAnimation();
            if (z3) {
                TextView textView = this.mCategoryTitle;
                ObjectAnimator ofInt = ObjectAnimator.ofInt(textView, "textColor", textView.getTextColors().getDefaultColor(), color);
                this.mAnimator = ofInt;
                ofInt.setEvaluator(new ArgbEvaluator());
                this.mAnimator.setDuration(500L);
                this.mAnimator.start();
            } else {
                this.mCategoryTitle.setTextColor(color);
            }
            if (z2) {
                int color2 = ContextCompat.getColor(context, R.color.landing_page_text_shadow_color);
                float integer = context.getResources().getInteger(R.integer.landingpage_category_title_shadow_offset) * 1.0f;
                this.mCategoryTitle.setShadowLayer(context.getResources().getInteger(R.integer.landingpage_category_title_shadow_radius) * 1.0f, integer, integer, color2);
            }
        }
    }
}
