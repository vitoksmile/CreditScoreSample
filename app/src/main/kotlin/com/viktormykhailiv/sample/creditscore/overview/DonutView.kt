package com.viktormykhailiv.sample.creditscore.overview

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.viktormykhailiv.sample.creditscore.R
import com.viktormykhailiv.sample.creditscore.theme.AppTheme

@Composable
fun DonutView(
    modifier: Modifier = Modifier,
    shape: Shape = CircleShape,
    colors: CreditScoreViewColors = CreditScoreViewDefaults.colors(),
    labelTextSize: TextUnit = 16.sp,
    creditScoreTextSize: TextUnit = 48.sp,
    borderStrokeWidth: Dp = 1.dp,
    progressPadding: Dp = 8.dp,
    progressStrokeWidth: Dp = 4.dp,
    contentPadding: Dp = 16.dp,
    creditScore: Int,
    minScore: Int,
    maxScore: Int,
) {
    val density = LocalDensity.current
    val progressStrokeWidthPx = with(density) {
        progressStrokeWidth.toPx()
    }

    val progress = (creditScore + minScore) / (maxScore - minScore).toFloat()
        .coerceAtLeast(1f)

    Column(
        modifier = modifier
            .aspectRatio(1f)
            .clip(shape)
            .border(
                width = borderStrokeWidth,
                color = colors.border,
                shape = shape,
            )
            .padding(progressPadding)
            .drawBehind {
                drawArc(
                    brush = colors.progress,
                    startAngle = 270f,
                    sweepAngle = 360f * progress,
                    useCenter = false,
                    style = Stroke(
                        width = progressStrokeWidthPx,
                        cap = StrokeCap.Round,
                    ),
                )
            }
            .padding(contentPadding),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Text(
            text = stringResource(R.string.your_credit_score),
            fontSize = labelTextSize,
            fontWeight = FontWeight.Medium,
            color = colors.label,
        )

        Text(
            text = creditScore.toString(),
            fontSize = creditScoreTextSize,
            fontWeight = FontWeight.Thin,
            color = colors.score,
        )

        Text(
            text = stringResource(R.string.credit_score_out_of, maxScore),
            fontSize = labelTextSize,
            fontWeight = FontWeight.Medium,
            color = colors.label,
        )
    }
}

@Immutable
data class CreditScoreViewColors(
    val border: Color,
    val progress: Brush,
    val label: Color,
    val score: Color,
)

object CreditScoreViewDefaults {

    fun colors(): CreditScoreViewColors =
        CreditScoreViewColors(
            border = Color.Gray,
            progress = Brush.linearGradient(
                colors = listOf(
                    Color(0xFFF44336),
                    Color(0xFFFFEB3B),
                ),
            ),
            label = Color.Black,
            score = Color(0xFFFFC107),
        )
}

@Composable
@Preview
private fun CreditScoreViewPreview() {
    AppTheme {
        DonutView(
            creditScore = 327,
            minScore = 0,
            maxScore = 700,
        )
    }
}
