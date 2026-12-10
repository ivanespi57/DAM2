package com.ivaespasi.ra2.up7

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.ivaespasi.ra2.up7.model.NavItem


@Composable
fun MiNavigationBar(modifier: Modifier = Modifier) {
    val itemList = listOf(
        NavItem("Home", Icons.Default.Home),
        NavItem("Favorite", Icons.Default.Favorite),
        NavItem("Profile", Icons.Default.Person),
    )
    var selectedIndex by remember {mutableIntStateOf(0)}
    NavigationBar(
        containerColor = Color.Gray,
        tonalElevation = 10.dp
    ){
        itemList.forEachIndexed {index, item->
            ivaespasiItem(item, isSelected = index == selectedIndex){
                selectedIndex = index
            }
        }
    }
}
@Composable
fun RowScope.ivaespasiItem(navItem:NavItem, isSelected:Boolean, onItemClick: () ->
Unit){
    NavigationBarItem(
        selected = isSelected,
        onClick = {onItemClick()},
        icon = {
            Icon(
                navItem.icono,
                contentDescription = ""
            )
        },
        label = { Text(navItem.nombre) },alwaysShowLabel = true,
        colors = NavigationBarItemDefaults.colors(
            selectedIconColor = Color.Red,
            selectedTextColor = Color.Red,
            indicatorColor = Color.White,
            unselectedIconColor = Color.White,
            unselectedTextColor = Color.White,
            disabledIconColor = Color.Gray,
            disabledTextColor = Color.Gray
        )
    )
}