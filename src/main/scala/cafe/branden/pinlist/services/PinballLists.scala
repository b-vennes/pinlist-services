package cafe.branden.pinlist.services

import cafe.branden.pinlist.services.commands.{AddTables, AddTablesResponse, CreateList, CreateListResponse}
import cafe.branden.pinlist.services.datamodels.{PinballTableEntity, PinballTablesListEntity}
import cafe.branden.pinlist.services.repositories.{PinballTableRepository, PinballTablesListRepository}

import scala.jdk.CollectionConverters.*

object PinballLists:
  def addTables(
                 command: AddTables,
                 pinballTables: PinballTableRepository
               ): AddTablesResponse =
    val addedEntities: List[PinballTableEntity] = command
      .tables()
      .asScala
      .toList
      .map(description =>
        PinballTableEntity(
          command.listID(),
          description.name(),
          description.year(),
          description.manufacturer(),
          description.notes()
        )
      )

    val savedIDs: List[Long] =
      pinballTables
        .saveAll(addedEntities.asJava)
        .asScala
        .map(_.id())
        .toList

    AddTablesResponse(savedIDs.map(Longs.toJava).asJava)

  def createList(command: CreateList, pinballLists: PinballTablesListRepository): CreateListResponse =
    CreateListResponse(
      pinballLists
        .save(
          PinballTablesListEntity(
            0L,
            command.name(),
            "everyone",
            Nil.asJava
          )
        )
        .id()
    )
