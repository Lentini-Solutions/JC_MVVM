package com.example.jcmvvm.memes.view

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jcmvvm.components.AntCoilImage
import com.example.jcmvvm.entities.Meme
import com.example.jcmvvm.R
import com.example.jcmvvm.ui.theme.Typography
import com.example.jcmvvm.ui.theme.WhiteTransparent

@Preview(showSystemUi = true)
@Composable
fun PreviewItemMeme(){
    ItemMeme(modifier = Modifier
        .padding(top = 24.dp),
        meme = Meme(
            61579, "Algo",
            "https://i.imgflip.com/1bij.jpg",
            335,568, 2
        )
    )
}

@Composable
fun ItemMeme(modifier: Modifier = Modifier, meme: Meme){

    Box(
        contentAlignment = Alignment.BottomCenter,
        modifier = Modifier.padding(vertical = 4.dp)

    ) {
        AntCoilImage(
            meme.url,
            shape = RectangleShape,
            modifier = Modifier.size(dimensionResource(R.dimen.img_size))
        )
        Card(
            Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = WhiteTransparent
            )
        ) {
            Text(
                text = meme.name,
                overflow = TextOverflow.Ellipsis,
                maxLines = 1,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(2.dp).fillMaxWidth(),
                style = Typography.titleLarge,
                fontSize = 18.sp
            )
        }
    }
}