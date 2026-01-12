package kz.rusmen.almatyplaces.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kz.rusmen.almatyplaces.R
import kz.rusmen.almatyplaces.data.local.LocalPlacesDataProvider
import kz.rusmen.almatyplaces.data.model.Place

@Composable
fun Detail(
    place: Place,
    isCategoryPlacesDetail: Boolean = false,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.padding(horizontal = 8.dp)
    ) {
        item {
            Image(
                painter = painterResource(place.img),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp),
                contentDescription = null,
                contentScale = ContentScale.Crop
            )
        }
        item {
            Column(
                modifier = Modifier.padding(8.dp, 16.dp)
            ) {
                if (isCategoryPlacesDetail) {
                    Text(
                        text = stringResource(place.title),
                        style = MaterialTheme.typography.titleMedium,
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }
                Text(
                    text = stringResource(place.description),
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Justify,
                    style = MaterialTheme.typography.bodyMedium,
                )
                Spacer(modifier = Modifier.height(16.dp))
                Row {
                    Text(
                        text = stringResource(R.string.address),
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = stringResource(place.address),
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
            }
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun DetailPreview() {
    Detail(
        place = LocalPlacesDataProvider.defaultPlace
    )
}
